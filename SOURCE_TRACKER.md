# Source tracker

[Home](README.md) · [Roadmap](LEARNING_ROADMAP.md) · [Progress](PROGRESS.md) · [Reference template](templates/source-reference.md)

## Verification snapshot

Independently rechecked 2026-12-27 from fresh playlist, watch-page and GitHub tree responses. The public YouTube playlist response contained 57 distinct video entries, with title, duration and watch ID for each. The independent playlist index listed 57 and contained the same 57 IDs. The public watch pages returned player status `OK` and advertised caption tracks for all 57 IDs. Player status was checked from metadata. End-to-end playback and full lecture review are pending. [Primary playlist](https://www.youtube.com/playlist?list=PLQEaRBV9gAFsR15tNo2QLF9d2qc-c018p) · [Independent index](https://playlist.tools/playlist/PLQEaRBV9gAFsR15tNo2QLF9d2qc-c018p)

The instructor repository has folders for lectures 01–57. The material inventory uses the complete Git tree at `be56708ae3824505662e14a6dce13662b26db070`. PDFs and Java files were identified by path. No repository-level license file was found in this snapshot. Link to materials while redistribution permission is unresolved. [Instructor snapshot](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070)

## Reading the tracker

- Caption language codes come from public watch-page metadata. `auto` means machine-generated. `Fetched` means a nonempty transcript payload was retrieved.
- All rows have verified metadata and file inventory. Each row records the current evidence and coverage status. Lecture timestamps are published as chapter markers or checked transcript locations, as labeled in the topic notes.
- Coverage refers to original learning content in this repository. `Pending` means no lecture coverage has been published.

## Repeatable source workflow

Use YouTube's **Show transcript** control to inspect published tracks and confirm cited timestamps. For local text retrieval, use the tested Python client one video at a time. It relies on YouTube endpoints that can change or reject automated requests. In a fresh environment with client 1.2.6, Hindi retrieval returned nonempty, time-ordered segments for all five Module 01 lectures and two additional samples.

| Lecture | Hindi track | Retrieved segments |
| --- | --- | --- |
| 1 | Manual | 739 |
| 2 | Auto | 1,009 |
| 3 | Auto | 1,762 |
| 4 | Auto | 1,398 |
| 5 | Auto | 881 |
| 29 | Auto | 2,189 |
| 57 | Auto | 2,305 |

Follow-up retrieval also succeeded for the auto-generated Hindi tracks of lectures 6, 7 and 8, with 3,163, 2,118 and 2,262 segments respectively. The remaining 47 Hindi payloads are untested. The yt-dlp 2025.10.14 subtitle-listing probe for lecture 1 returned “The page needs to be reloaded.”

Sampling the timed Hindi captions alongside Module 01 PDFs and available Java files showed that the explanation sequence and example intent can be recovered for original English notes. Automatic captions need manual checks of exact names, operators, numeric literals and any steps shown only on screen. This describes the initial feasibility check. Subsequent review and notes are recorded by lecture below.

```sh
mkdir -p .source-cache
# Use a current Python 3 build with OpenSSL.
python3 -m venv .source-cache/venv
.source-cache/venv/bin/python -m pip install 'youtube-transcript-api==1.2.6'
.source-cache/venv/bin/python - <<'PYTHON'
import json
from pathlib import Path
from youtube_transcript_api import YouTubeTranscriptApi

video_id = "LBqE4YOvhyc"
api = YouTubeTranscriptApi()
tracks = api.list(video_id)
print(tracks)
transcript = tracks.find_transcript(["hi"]).fetch()
if not len(transcript):
    raise SystemExit("Empty transcript")
Path(f".source-cache/{video_id}.json").write_text(
    json.dumps(transcript.to_raw_data(), ensure_ascii=False), encoding="utf-8"
)
PYTHON
```

Use the corresponding video ID and advertised track for other rows. Check auto-caption terminology and timestamps against the video before citing them. If a payload fails, use the watch page transcript or manually check playback and record any resulting evidence gap. Keep all raw caption data inside ignored `.source-cache/`.

For upstream file inventories, use the GitHub tree API or inspect a local checkout. Keep upstream copies in the same ignored directory.

```sh
git clone https://github.com/adityatandon15/Java-Full-Course.git .source-cache/instructor
git -C .source-cache/instructor ls-tree -r --name-only be56708ae3824505662e14a6dce13662b26db070
```

The approved module mapping is preserved below. Lecture #1 is mapped by position. Titles are stored as displayed by YouTube.

## Lecture inventory

### Module 01

[Java Fundamentals](modules/01-java-fundamentals/README.md) · Lectures 1–5

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | [JAVA Full Course \| Introduction to JAVA \| Java Full Course for Beginners in 2026](https://www.youtube.com/watch?v=LBqE4YOvhyc) | 59:07 | hi manual, hi auto · Fetched hi | [1 PDF](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2001) | Manual Hindi captions and pinned PDF reviewed | Verified |
| 2 | [Write Your First JAVA Program \| JVM, JDK & JRE Explained \| JSE vs JEE vs JME \| JAVA Full Course #2](https://www.youtube.com/watch?v=pdS8_smlsXA) | 41:34 | hi auto · Fetched hi | [1 PDF](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2002) | Auto Hindi captions and pinned PDF reviewed | Verified |
| 3 | [Java Variables & Data Types Explained \| Identifiers, Literals, Keywords \| JAVA Full Course #3](https://www.youtube.com/watch?v=NtmULLvsABc) | 1:06:43 | hi auto · Fetched hi | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2003) | Auto Hindi captions, pinned PDF and Demo.java reviewed | Verified |
| 4 | [How Java Stores Negative & Floating Point Numbers \| Java Full Course #4](https://www.youtube.com/watch?v=iV8hy9DdKFM) | 57:55 | hi auto · Fetched hi | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2004) | Auto Hindi captions, pinned PDF and Demo.java reviewed | Verified |
| 5 | [Java Type Conversions & Type Promotions Explained \| Casting in Java \| Java Full Course #5](https://www.youtube.com/watch?v=QpWha2cLS1c) | 36:43 | hi auto · Fetched hi | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2005) | Auto Hindi captions, pinned PDF and both Java files reviewed | Verified |

#### Module 01 review checkpoint

The five pinned PDFs were rendered and assessed using page-level OCR. Published chapter positions and corresponding caption samples were checked for all five lectures. Chapter links in the notes point to the creator's chapter markers. Lecture 1 continuous caption review is complete through the closing remarks. Its walkthrough distinguishes native linking and ISA contracts from the portable class-file format and separates historical applet security from modern service isolation. Lecture 2 continuous caption review is also complete. Its notes distinguish source compilation, interpretation, JIT compilation and reconstructed IDE views of class files. The on-screen demonstration was checked through captions and a locally reproduced workflow with original code. Lecture 3 continuous caption review and the pinned source example are complete. Lecture 4 continuous caption review and the pinned example are complete. Its notes cover two’s complement, normal and exceptional floating-point encodings, and correct the truncation shorthand for decimal literal conversion. Lecture 5 continuous caption review and both pinned code examples are complete. The notes clarify signed narrowing and per-operation promotion. Handwritten notation and exact on-screen examples need confirmation where OCR and captions are ambiguous.

### Module 02

[Operators and Control Flow](modules/02-operators-and-control-flow/README.md) · Lectures 6–8

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 6 | [Java Operators \| Arithmetic + Unary + Logical + Bitwise + Assignment Operators \| Java Full Course #6](https://www.youtube.com/watch?v=Tdq4fmDCJH8) | 2:08:10 | hi auto · Fetched hi | [1 PDF, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2006) | Auto Hindi captions, pinned PDF and four Java files reviewed | Verified |
| 7 | [Java Conditional Statements \| If, If-Else, If-Else-If Ladder, Switch Explained \| Full Java Course #7](https://www.youtube.com/watch?v=cdNhXVb5j7o) | 1:21:29 | hi auto · Fetched hi | [2 PDFs, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2007) | Auto Hindi captions, both PDFs and both Java files reviewed | Verified |
| 8 | [Java Loops & Jump Statements \| for, while, do-while, break, continue Explained \| Java Full Course #8](https://www.youtube.com/watch?v=d6hNDJrj1bw) | 1:25:07 | hi auto · Fetched hi | [2 PDFs, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2008) | Auto Hindi captions, both PDFs and both Java files reviewed | Verified |

#### Module 02 review checkpoint

Lecture 6 captions, notes and all four pinned Java source files were reviewed. The pinned `Demo4.java` redeclares several locals in one scope. The repository’s executable example demonstrates the rules using original, compiling code. Lecture 7 captions, both PDFs and both Java files were reviewed. Local disassembly confirmed the dense and sparse bytecode examples. The nested source example illustrates outer fall-through after the inner switch completes. Lecture 8 continuous captions and pinned materials were reviewed. The notes reconcile progress, scope, early exit and bounded trial division with Java 21 behavior.

### Module 03

[Arrays and Functions](modules/03-arrays-and-functions/README.md) · Lectures 9–11

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 9 | [Introduction to Arrays \| Declaration, Initialization, Traversal \| String Intro \| Java Full Course #9](https://www.youtube.com/watch?v=ajNs-dylWIM) | 1:47:01 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2009) | Metadata verified | Pending |
| 10 | [How Arrays work in Java \| Heap, Contiguous Storage, Random Access \| Java Full Course #10](https://www.youtube.com/watch?v=Qg73uiG9b6A) | 54:03 | hi auto | [1 PDF](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2010) | Metadata verified | Pending |
| 11 | [Java Functions Deep Dive \| Recursion \| Method Overloading \| Java Full Course #11](https://www.youtube.com/watch?v=IhtjMWXwNCc) | 1:24:50 | hi auto | [1 PDF, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2011) | Metadata verified | Pending |

### Module 04

[Object-Oriented Programming](modules/04-object-oriented-programming/README.md) · Lectures 12–18

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 12 | [Object Oriented Programming  in Java \| Classes, Objects, new Keyword \| Java Full Course #12](https://www.youtube.com/watch?v=tmXD7Kzun54) | 1:05:11 | hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2012) | Metadata verified | Pending |
| 13 | [Constructors in Java \| Constructor Chaining, Overloading & this \| Java Full Course #13](https://www.youtube.com/watch?v=RADpqk79IzQ) | 58:02 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2013) | Metadata verified | Pending |
| 14 | [Objects Deep Dive \| Size, Call by Value vs Reference \| Shallow vs Deep Copy \| Java Full Course #14](https://www.youtube.com/watch?v=7yd5qO2TPr0) | 44:21 | hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2014) | Metadata verified | Pending |
| 15 | [Static & Final in Java \| Static Methods, Blocks & String[] args \| Java Full Course #15](https://www.youtube.com/watch?v=Lyg4ZcrjUBw) | 45:28 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2015) | Metadata verified | Pending |
| 16 | [Encapsulation & Inheritance in Java \| Java Packages & Super Keyword \| Java Full Course #16](https://www.youtube.com/watch?v=jfLpzL1VW7Q) | 1:38:02 | en-US auto, hi auto | [1 PDF, 8 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2016) | Metadata verified | Pending |
| 17 | [Abstraction & Polymorphism in Depth \| Abstract Class vs Interfaces \| Java Full Course #17](https://www.youtube.com/watch?v=-L9BcU6Xk2c) | 1:28:01 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2017) | Metadata verified | Pending |
| 18 | [AutoBoxing, Abstract classes & POJOs \| Why only one public class in java file \| Java Full Course #18](https://www.youtube.com/watch?v=crVwHNW-fX8) | 1:12:01 | hi auto | [1 PDF, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2018) | Metadata verified | Pending |

### Module 05

[Advanced Classes, I/O and Interfaces](modules/05-advanced-classes-io-and-interfaces/README.md) · Lectures 19–24

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 19 | [Java Nested Classes \| Static Nested, Inner, Local & Anonymous Classes \| Java Full Course #19](https://www.youtube.com/watch?v=0LaBK28_470) | 1:20:58 | hi auto | [1 PDF, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2019) | Metadata verified | Pending |
| 20 | [Java I/O Deep Dive \| InputStreams, System.in, Scanner vs BufferedReader \| Java Full Course #20](https://www.youtube.com/watch?v=yfMWLZGEPwo) | 1:11:13 | hi auto | [1 PDF, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2020) | Metadata verified | Pending |
| 21 | [Immutable Classes in Java \| How to Create Immutable Objects \| Java Full Course #21](https://www.youtube.com/watch?v=vgQVz5OdFws) | 35:04 | en-US auto, hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2021) | Metadata verified | Pending |
| 22 | [Most Important Class in Java \| Object Class (equals, hashCode, toString) \| Java Full Course #22](https://www.youtube.com/watch?v=541Zpv6sOKo) | 1:07:31 | hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2022) | Metadata verified | Pending |
| 23 | [Java Enums \| Why Not Use int/String for Constants? \| Java Full Course #23](https://www.youtube.com/watch?v=oXhy5dT-0Qs) | 1:12:09 | en-US auto, hi auto | [1 PDF, 5 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2023) | Metadata verified | Pending |
| 24 | [Java Interfaces Deep Dive \| Default Methods, Functional, Marker Interfaces \| Java Full Course #24](https://www.youtube.com/watch?v=YLLFHuStkW8) | 59:55 | en-US auto, hi auto | [2 PDFs, 7 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2024) | Metadata verified | Pending |

### Module 06

[Strings](modules/06-strings/README.md) · Lectures 25–26

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 25 | [Java Strings \| String Pool, Immutability, Internals \| Java Full Course #25](https://www.youtube.com/watch?v=N0b8lRXtK_Y) | 1:08:59 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2025) | Metadata verified | Pending |
| 26 | [Java Strings Part 2 \| All String Methods + StringBuilder vs StringBuffer \| Java Full Course #26](https://www.youtube.com/watch?v=JcAD9a22Rks) | 1:15:55 | bn auto, en-US auto, hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2026) | Metadata verified | Pending |

### Module 07

[Generics and Wildcards](modules/07-generics-and-wildcards/README.md) · Lectures 27–28

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 27 | [Java Generics Deep Dive \| Bounded Types using extends \| Java Full Course #27](https://www.youtube.com/watch?v=Y7X_ReDF3x8) | 1:05:08 | hi auto | [1 PDF, 7 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2027) | Metadata verified | Pending |
| 28 | [Wildcards in Generics \| ?, ? extends, ? super  \| Java Full Course #28](https://www.youtube.com/watch?v=Opb2q2WSyes) | 1:22:24 | en-US auto, hi auto | [1 PDF, 5 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2028) | Metadata verified | Pending |

### Module 08

[Collections Framework](modules/08-collections-framework/README.md) · Lectures 29–36

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 29 | [Java Collection Framework Explained \| Data Structures + Complete Hierarchy \| Java Full Course #29](https://www.youtube.com/watch?v=mW2OO6d6_BE) | 1:15:58 | en-US auto, hi auto · Fetched hi | [1 PDF](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2029) | Metadata verified | Pending |
| 30 | [Iterable Interface in Java \| Why Iterator Exists? \| For-Each Loop \| Java Full Course #30](https://www.youtube.com/watch?v=LVwpxEZ6uMQ) | 1:16:01 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2030) | Metadata verified | Pending |
| 31 | [Java Collection Interface Deep Dive \| Methods & Internals \| Java Full Course #31](https://www.youtube.com/watch?v=cazzzwdLAkQ) | 29:15 | en-US auto, hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2031) | Metadata verified | Pending |
| 32 | [Java List Interface Deep Dive \| ArrayList, LinkedList, Vector, Stack \| Java Full Course #32](https://www.youtube.com/watch?v=OfNtIOGDqzY) | 44:38 | en-US auto, hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2032) | Metadata verified | Pending |
| 33 | [Set & Map Interface in Java \| Internal Working of HashMap, HashSet & TreeMap \| Java Full Course #33](https://www.youtube.com/watch?v=kzZ1TlGTWmY) | 1:37:28 | hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2033) | Metadata verified | Pending |
| 34 | [Set & Map Methods Explained \| EnumMaps, IdentityHashMaps & More \| Java Full Course #34](https://www.youtube.com/watch?v=b1Uj_2MPBwA) | 1:11:20 | hi auto | [1 PDF, 5 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2034) | Metadata verified | Pending |
| 35 | [Java Queue Interface Deep Dive \| PriorityQueue & Heap Explained \| Java Full Course #35](https://www.youtube.com/watch?v=zj0-JIc5oPw) | 1:17:25 | hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2035) | Metadata verified | Pending |
| 36 | [Comparable Interface in Java \| Collections class \| Comparing Objects \| Java Full Course #36](https://www.youtube.com/watch?v=uUo7AV02vJM) | 44:35 | hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2036) | Metadata verified | Pending |

### Module 09

[Functional Programming](modules/09-functional-programming/README.md) · Lectures 37–42

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 37 | [Java Lambdas & Functional Interfaces \| Comparator Interface \| Java Full Course #37](https://www.youtube.com/watch?v=0V-w2BywAM0) | 49:38 | en-US auto, hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2037) | Metadata verified | Pending |
| 38 | [Lambdas & Functional Interface Deep Dive \| Method References & Composition \| Java Full Course #38](https://www.youtube.com/watch?v=IsC0Ms2iFi8) | 1:55:09 | hi auto | [1 PDF, 6 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2038) | Metadata verified | Pending |
| 39 | [Introduction to Java Streams \| Creation & Architecture \| Java Full Course #39](https://www.youtube.com/watch?v=-jHyDEXHr_U) | 1:03:20 | hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2039) | Metadata verified | Pending |
| 40 | [Java Stream Methods Deep Dive \| All Intermediate & Terminal Operations \| Java Full Course #40](https://www.youtube.com/watch?v=xqfOH5EA8xo) | 1:00:12 | hi auto | [1 PDF, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2040) | Metadata verified | Pending |
| 41 | [Java Optional Explained from Scratch \| All Methods + Streams Integration \| Java Full Course #41](https://www.youtube.com/watch?v=Q75kCaNa35Y) | 1:16:34 | bn auto, hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2041) | Metadata verified | Pending |
| 42 | [Parallel Streams in Java Explained \| Primitive Optional Classes \| Java Full Course #42](https://www.youtube.com/watch?v=zrtVQ1ev_0w) | 42:35 | hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2042) | Metadata verified | Pending |

### Module 10

[Exception Handling](modules/10-exception-handling/README.md) · Lectures 43–44

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 43 | [Java Exception Handling from Scratch \| Exceptions vs Errors \| Java Full Course #43](https://www.youtube.com/watch?v=mJg9iQZJEpw) | 55:46 | hi auto | [1 PDF, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2043) | Metadata verified | Pending |
| 44 | [Exception Hierarchy Deep Dive \| throw vs throws \| Custom Exceptions \| Java Full Course #44](https://www.youtube.com/watch?v=xTxscoajikw) | 1:05:23 | hi auto | [1 PDF, 6 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2044) | Metadata verified | Pending |

### Module 11

[JVM and Memory Management](modules/11-jvm-and-memory-management/README.md) · Lectures 45–46

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 45 | [Java Memory Management Explained in Depth \| Stack, Heap, Method Area & PC \| Java Full Course #45](https://www.youtube.com/watch?v=kjETbH63Pco) | 1:04:10 | en-US auto, hi auto | [1 PDF, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2045) | Metadata verified | Pending |
| 46 | [Java Heap Memory Deep Dive \| Garbage Collection Algorithms Explained \| Java Full Course #46](https://www.youtube.com/watch?v=b2HSqC0RGsM) | 1:02:53 | hi auto | [1 PDF, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2046) | Metadata verified | Pending |

### Module 12

[Multithreading and Concurrency](modules/12-multithreading-and-concurrency/README.md) · Lectures 47–57

| Lecture | Actual title and URL | Duration | Captions | Instructor materials | Source review | Coverage |
| --- | --- | --- | --- | --- | --- | --- |
| 47 | [Introduction to Multithreading in Java \| Process vs Thread  \| Java Full Course #47](https://www.youtube.com/watch?v=fyAW0W526RM) | 51:38 | hi auto | [2 PDFs, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2047) | Metadata verified | Pending |
| 48 | [Java Thread Creation & Lifecycle Explained from Scratch \| Java Full Course #48](https://www.youtube.com/watch?v=cVRdeQFP5IM) | 1:01:00 | hi auto | [2 PDFs, 6 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2048) | Metadata verified | Pending |
| 49 | [Thread Methods \| sleep, join, yield, interrupt, isAlive, priority & more \| Java Full Course #49](https://www.youtube.com/watch?v=ZPxJby0GeOQ) | 39:05 | hi auto | [1 PDF, 8 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2049) | Metadata verified | Pending |
| 50 | [Problems in Multithreading \| Race Condition, Visibility, Ordering Explained \| Java Full Course #50](https://www.youtube.com/watch?v=lrrdN_c0HQ4) | 55:54 | hi auto | [2 PDFs, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2050) | Metadata verified | Pending |
| 51 | [Monitor Locks in Java \| Synchronized Keyword, Static Sync & Custom Locks \| Java Full Course #51](https://www.youtube.com/watch?v=k9sURAu0xT8) | 47:57 | hi auto | [2 PDFs, 5 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2051) | Metadata verified | Pending |
| 52 | [Inter Thread Communication in Java \| wait(), notify(), notifyAll() Deep Dive \| Java Full Course #52](https://www.youtube.com/watch?v=EZS19NLnsvc) | 1:03:17 | hi auto | [2 PDFs, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2052) | Metadata verified | Pending |
| 53 | [Java Locks \| ReentrantLock, ReadWriteLock, StampedLock, Semaphore & Condition \| Java Full Course #53](https://www.youtube.com/watch?v=JW6-TCU0iS4) | 1:20:05 | hi auto | [2 PDFs, 3 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2053) | Metadata verified | Pending |
| 54 | [Lock-Free Concurrency in Java \| AtomicVariables & CAS Explained \| Java Full Course #54](https://www.youtube.com/watch?v=ujF2gNsCfBE) | 49:07 | hi auto | [2 PDFs, 2 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2054) | Metadata verified | Pending |
| 55 | [Lock-Free Concurrency in Java - 2 \| CAS Retry, Compare-and-Swap & ABA Problem \| Java Full Course #55](https://www.youtube.com/watch?v=2nBJPpERul4) | 31:29 | en-US auto, hi auto | [2 PDFs, 1 Java file](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2055) | Metadata verified | Pending |
| 56 | [Executor Framework Deep Dive \| ThreadPool, Future & Callable \| Java Full Course #56](https://www.youtube.com/watch?v=VPtaTUSaBOM) | 1:19:14 | hi auto | [2 PDFs, 4 Java files](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2056) | Metadata verified | Pending |
| 57 | [CompletableFuture, Fork-Join Pool, ThreadLocal & Virtual Threads \| Java Full Course #57](https://www.youtube.com/watch?v=FGN225TiXaE) | 1:22:18 | bn auto, en-US auto, hi auto · Fetched hi | [1 PDF](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2057) | Metadata verified | Pending |
