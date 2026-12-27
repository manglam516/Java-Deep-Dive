# Documentation standards

[Home](README.md) · [Templates](templates/README.md) · [Source tracker](SOURCE_TRACKER.md)

## Teaching sequence

Start with a definition, motivation and first-principles intuition. Then explain behavior, internal mechanics and the execution sequence. Use GitHub-compatible Mermaid for relationships and flows and show memory representations when they help explain identity, lifetime, data layout or concurrency. Label conceptual memory diagrams and state platform assumptions for implementation diagrams.

Provide an original, executable Java 21 example and a step-by-step dry run with input, state changes and output. Explain edge cases, common mistakes and misleading shortcuts. Include a C++ comparison where it clarifies behavior, with the assumptions on both sides. State time and auxiliary space complexity with input variables and distinguish worst-case, average and amortized costs where relevant.

Explain alternatives and trade-offs, when to use or avoid each option, and how the decision appears in backend Java, LLD, or Spring Boot code. Finish with practice problems and solutions, interview questions with detailed answers, and a quick revision summary. Omit inapplicable sections when they add filler. Refer to related topics when material already has a home.

## Evidence and attribution

| Label | Evidence |
| --- | --- |
| Lecture verified | Confirmed in the video or a checked transcript. Cite video ID and verified timestamp or range. |
| Instructor material | Confirmed in a PDF, slide or example. Cite the pinned commit and page or path. Use a separate lecture citation if attributing it to the video. |
| Java SE guarantee | Cite the Java 21 JLS, JVMS, or API contract with a section or member anchor. |
| OpenJDK implementation | Cite a pinned release tag or commit and source path. Name the JVM and platform where relevant. |
| Supplementary | Attribute material beyond the lecture. For an experiment, record JDK build, environment and reproduction steps. |
| Unavailable or unverified | Record the source, access date, and evidence gap in the tracker. Keep affected claims and coverage pending. |

A video description, an upstream file listing and automatic captions are useful leads. Verify technical wording and every cited timestamp against the video or a reliable transcript. Record unavailable evidence as pending. Use the relevant specification when course terminology differs from Java's defined semantics.

Before marking any lecture covered, review the accessible timed transcript and corresponding instructor materials. For Hindi-to-English synthesis, group adjacent captions by argument, preserve the reasoning and example sequence, and verify identifiers, literals, operators and output against code, slides or playback. Use original English prose and examples. Record where a caption is unclear or an on-screen step is missing. Use playback as the fallback for an inaccessible transcript, and document which sources were reviewed.

Use the claim's evidence to choose the reference.

```mermaid
flowchart TD
    Claim["Identify the claim"] --> Evidence{"What supports it?"}
    Evidence -->|Course content| Lecture["Verify the timestamp"]
    Evidence -->|Java SE contract| Spec["Cite the specification or API"]
    Evidence -->|Implementation| Source["Pin the source revision"]
    Evidence -->|Additional material| Supplement["Cite the source or record the experiment"]
```

Use original prose, diagrams and examples. Link to instructor code, PDFs and captions. Redistribute material only with applicable permission and attribution. Keep downloaded source and transcript data under ignored `.source-cache/`.

## Files and navigation

Each module README links home, to the roadmap and source tracker, and to its topic index. Put topic files directly in the module directory using descriptive kebab-case names. Link from each topic back to its module and to existing revision and interview resources. Revision and interview pages link back to the module and the relevant topic. Add links as pages become available.

Keep Mermaid in fenced `mermaid` blocks with a GitHub-supported diagram type. Favor simple labels and avoid external themes and HTML-dependent layout. Use descriptive Markdown link labels and relative paths for navigation. Use headings for stable anchors.

## Runnable examples

Use `modules/<module>/examples/<example>/` with direct, package-free Java sources. Each directory compiles independently so class names may be reused across examples. Document the entry class, exact launch command, expected behavior and edge cases in its topic. For automated checks, add a package-free `ExampleTest.java` with a public static `main`. The runner enables assertions and fails on any uncaught error. Keep examples bounded and deterministic, particularly when concurrency is involved.
