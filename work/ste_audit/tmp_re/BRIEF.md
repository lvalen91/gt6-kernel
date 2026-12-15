STE rewrite brief (shared by all worker agents)

GOAL: make prose in TSV cells and in C/H comments comply with ASD-STE100 Simplified Technical English (Issue 8 style). Do not change technical content or code.

ROOTS
- Live files: /Volumes/stuff/projects/GT6-Kernel/re/<relpath>
- Pristine originals (read-only reference, never edit): /Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_re/orig/<relpath>
- Tools: /Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_re/tools/ (read the docstrings)
- Your outputs: /Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_re/maps/map_<G>.tsv, maps/crules_<G>.tsv, logs/tsv_<G>.tsv  (<G> = your group id)
- No network, no device, no VM. Edit nothing outside your assigned files and your own map/crules/log files.

STE RULES
- Approved words with approved meaning and part of speech. Technical names (identifiers, part names, register names, file names) and technical verbs (read, write, probe, map, compile, decompile, disassemble, enable, disable, reset, ...) are permitted.
- Replace: via -> through/with/by; utilize -> use; ensure -> make sure; perform -> do; obtain/retrieve/acquire -> get; since/as (cause) -> because; e.g. -> for example; i.e. -> that is; etc. -> list the items or remove; however -> but; thus/hence/therefore -> because of this / as a result; additionally/furthermore/moreover -> also; prior to -> before; currently -> now; require(d) -> necessary / must have; provide -> give/supply; determine -> find/identify; exist -> is/are; whether -> if; identical -> same; sufficient -> enough; attempt -> try; various -> different; appears to / likely -> state the fact, or "possibly"/"probably" with the label kept.
- Procedural sentences max 20 words; descriptive max 25 words; one fact or instruction per sentence (split long sentences; a semicolon list of short facts in a table cell is acceptable).
- Active voice. Passive only in descriptive text when the agent is unknown. Simple tenses (present, past, future). No contractions. Avoid -ing forms as nouns or adjectives ("the reading of X" -> "read X"; "matching node" -> "node that matches"), except fixed technical names. Avoid noun clusters of more than 3 words, except fixed technical names.
- WARNING:/CAUTION: goes before the step it applies to, where a risk to the unit exists.
- No opinions, no narration ("we", "I", "faithful", "nice", "interestingly", "it turns out", "note that" -> "NOTE:" or a plain statement).
- Short table fragments ("page select page 0", "init table entry; meaning UNKNOWN") are acceptable as they are. Do not rewrite text that already complies. Do not "improve" style beyond STE.

HARD CONSTRAINTS
- TSV: do not change header row, row ids, column count, labels (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN/NOT RUN/FAILED, also text such as "INFERENCE(upstream Linux knowledge)"), numbers, hex values, addresses, register names, identifiers, paths, file:line citations, sha256 values, command ids, commands (command columns: do not touch), quoted binary/log strings (keep verbatim, including the quotes). Cells that are pure data (paths, library names, commands, frames, values) stay as they are.
- C/H: change ONLY comment text (// and /* */). Do not change code, identifiers, string literals, #defines, register tables, or line order outside comments. Keep SPDX lines, copyright/licence lines and author attributions verbatim. Keep kernel-doc structure (/** ... */, @param lines, "Return:" lines) and address citations in comments ("/* 0xffffff80087a8f20 */"). Keep the same number of comments (do not merge or split comment blocks; you may add or remove lines inside one block). Keep comment alignment roughly as it was.
- If a rewrite could change the meaning and you are not sure, keep the original text and list it as a "meaning-check" item in your report.

HOW TO WORK
TSV:
 1. python3 tools/dump_cells.py <relpath>   -> unique prose cells (count, column, lint hints, cell). The lint is only a hint: it misses passive voice, long sentences inside parentheses, narration; it also has false positives (for example "etc/vintf/..." is a path).
 2. Write map lines to maps/map_<G>.tsv: relpath<TAB>old_cell<TAB>new_cell<TAB>rule[<TAB>column_name]. old_cell is the exact full cell text from the ORIGINAL. Best: generate the map with a small Python script (keeps exact text, no tab errors). Rule text: short, for example "Approved words (via->through)", "Sentence length/one fact per sentence", "Active voice", "No -ing nouns", "Noun clusters", "No narration/opinion", "No contractions", "Approved words (e.g.->for example)". Combine with "; ".
 3. python3 tools/apply_tsv.py maps/map_<G>.tsv logs/tsv_<G>.tsv   -> rebuilds each mapped file from the original and applies the map. It REJECTS an entry if any protected token (hex, number, path, file:line, label, quoted string, identifier with _, CamelCase, UPPERCASE word, func()) is lost. Fix rejected entries (keep every token). Exit code must be 0. Re-run after every map change (it is idempotent).
C/H:
 1. Edit comments in the live file under re/ (Edit tool or careful Python on comment spans only; tools/stelib.py has split_c()/comments()).
 2. Write maps/crules_<G>.tsv lines: relpath<TAB>old_line_number<TAB>rule (old_line_number = line where the comment starts in the ORIGINAL file; check_c.py prints them).
 3. python3 tools/check_c.py <relpath> maps/crules_<G>.tsv   -> must print rc=0 (stripped code byte-identical, same comment count). WARN lines show lost tokens in a comment: fix them.

REPORT (final message, short): files changed; number of TSV cells changed and comments changed per file; most-used rules; meaning-check items (file, location, text, reason); final exit codes of apply_tsv.py and each check_c.py. Do not write report .md files.
