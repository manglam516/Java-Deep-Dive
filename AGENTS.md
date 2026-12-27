# Repository instructions

Read [the documentation standards](DOCUMENTATION_STANDARDS.md), [source tracker](SOURCE_TRACKER.md) and [progress log](PROGRESS.md) before changing learning material. Keep the approved module numbering and lecture ranges in the [roadmap](LEARNING_ROADMAP.md).

- Use Java 21 without preview features by default. Label other releases, JVMs and implementation assumptions explicitly.
- Follow the relevant [template](templates/README.md). Explain why a concept exists, how it works, when to use it and when to avoid it. Write for a learner who knows C++ and DSA and has Java backend experience.
- Verify lecture claims and timestamps at the source. Cite specification guarantees, API contracts and pinned OpenJDK internals separately. Label supplemental analysis and experiments.
- For every module, review the accessible transcripts and corresponding instructor materials for each lecture before claiming coverage. Use playback to verify ambiguous captions and on-screen examples. Record inaccessible sources and any unresolved claims in the source tracker, and leave unsupported coverage pending.
- Write original prose, diagrams, exercises and runnable code. Keep transcripts and upstream copies in the ignored `.source-cache/` directory. Link to upstream materials and respect their licenses.
- Maintain relative navigation among modules, topics and revision resources. Update source review and learning coverage separately after validation.
- Use the checks in [Contributing](CONTRIBUTING.md). Report skipped or blocked checks explicitly.

For course execution and recovery, follow [the autonomous workflow](AUTONOMOUS_EXECUTION.md) and reconcile [the session checkpoint](SESSION_STATE.md) with Git before resuming.
