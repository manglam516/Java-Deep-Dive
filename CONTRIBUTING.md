# Contributing

[Home](README.md) · [Standards](DOCUMENTATION_STANDARDS.md) · [Templates](templates/README.md)

Choose a lecture or topic in [Progress](PROGRESS.md) and inspect its evidence in the [source tracker](SOURCE_TRACKER.md). Write original examples and explanations. Update the module index, coverage, and source verification when the work is ready for review.

## Local checks

Use Node 24 and a JDK 21 on `PATH` for parity with CI. Run from the repository root.

```sh
npm ci
npm run check:docs
bash .github/scripts/check-java.sh
```

The documentation check lints Markdown, checks relative Markdown links and heading fragments, and parses Mermaid blocks. Mermaid rendering can also be checked in GitHub's preview. The Java runner reports compilation and automated test skips separately when no examples or test entry points exist.

To scan a checkout without a commit, run Gitleaks against the prospective Git files in a temporary directory. CI scans Git history with Gitleaks 8.24.3.

```sh
scan_dir=$(mktemp -d)
git ls-files -z --cached --others --exclude-standard |
  tar -cf - --null -T - | tar -xf - -C "$scan_dir"
gitleaks dir --redact "$scan_dir"
scan_status=$?
rm -rf "$scan_dir"
test "$scan_status" -eq 0
```

## Documentation tooling advisories

As of 2026-12-27, `npm audit` reports four low-severity entries in the Markdown lint dependency chain. These represent one underlying KaTeX advisory propagated through `micromark-extension-math`, `markdownlint`, and `markdownlint-cli2`. The patched KaTeX 0.18.2 is outside the current math extension's declared `^0.16.0` range. No compatible fix was available at audit time. [KaTeX advisory](https://github.com/advisories/GHSA-238p-pmpm-9mq7)

The repository uses these packages for development-time Markdown linting. It does not render KaTeX output or enable trusted KaTeX rendering, so the advisory's trust bypass is outside the configured workflow. Recheck this dependency chain when updating the linter.
