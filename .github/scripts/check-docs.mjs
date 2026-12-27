import { execFileSync } from 'node:child_process';
import { existsSync, readFileSync, statSync } from 'node:fs';
import path from 'node:path';
import GithubSlugger from 'github-slugger';
import { JSDOM } from 'jsdom';
import MarkdownIt from 'markdown-it';

const markdown = new MarkdownIt();
const documents = new Map();
const repositoryFiles = execFileSync('git', ['ls-files', '-z', '--cached', '--others', '--exclude-standard'], {
  encoding: 'utf8',
}).split('\0').filter(Boolean);
const availableFiles = new Set(repositoryFiles.map(file => path.resolve(file)));
const files = repositoryFiles.filter(file => file.endsWith('.md') && existsSync(file));

function readDocument(file) {
  if (!documents.has(file)) {
    const tokens = markdown.parse(readFileSync(file, 'utf8'), {});
    const slugger = new GithubSlugger();
    const anchors = new Set();
    for (const [index, token] of tokens.entries()) {
      if (token.type === 'heading_open') {
        const heading = tokens[index + 1].children.map(child => child.content).join('');
        anchors.add(slugger.slug(heading));
      }
    }
    documents.set(file, { tokens, anchors });
  }
  return documents.get(file);
}

function checkTarget(file, href, isImage) {
  if (/^(?:[a-z][a-z\d+.-]*:|\/\/)/i.test(href)) return;
  const [location, fragment] = href.split('#', 2);
  const linkPath = decodeURIComponent(location.split('?')[0]);
  let target = path.resolve(file);
  if (linkPath.startsWith('/')) {
    target = path.resolve(`.${linkPath}`);
  } else if (linkPath) {
    target = path.resolve(path.dirname(file), linkPath);
  }
  if (!existsSync(target)) throw new Error(`Missing target ${href}`);
  if (statSync(target).isDirectory() && !isImage) target = path.join(target, 'README.md');
  if (!availableFiles.has(target) || !existsSync(target)) {
    throw new Error(`Target is outside the repository file set: ${href}`);
  }
  if (fragment && target.endsWith('.md') && !readDocument(target).anchors.has(decodeURIComponent(fragment))) {
    throw new Error(`Missing heading for ${href}`);
  }
  return true;
}

const { window } = new JSDOM('');
globalThis.window = window;
const { default: mermaid } = await import('mermaid');
mermaid.initialize({ startOnLoad: false, securityLevel: 'strict' });

let diagrams = 0;
let links = 0;
for (const file of new Set(files)) {
  for (const token of readDocument(file).tokens) {
    try {
      if (token.type === 'fence' && token.info.trim() === 'mermaid') {
        await mermaid.parse(token.content);
        diagrams++;
      }
      for (const child of token.children ?? []) {
        if (child.type === 'link_open' || child.type === 'image') {
          const isImage = child.type === 'image';
          if (checkTarget(file, child.attrGet(isImage ? 'src' : 'href'), isImage)) links++;
        }
      }
    } catch (error) {
      console.error(`${file}:${(token.map?.[0] ?? 0) + 1}: ${error.message}`);
      process.exitCode = 1;
    }
  }
}
window.close();
console.log(`Validated ${links} internal Markdown links and image references and parsed ${diagrams} Mermaid diagrams.`);
