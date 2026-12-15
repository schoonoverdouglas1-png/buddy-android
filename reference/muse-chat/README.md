# Reference asset — Muse Chat 1.0 APK

**File:** `MuseChat-1.0.apk` (37,440 bytes)
**SHA-256:** `bdd2e10dc04259b338adfadd888d64b966e9757f4fd27547c0fab379cf908877`

## What it is

Muse Chat 1.0 — a house-built Android chat app, built by the house pipeline on
Dec 15, 2026 from Gemini's Muse Chat source (the one-APK reformation of Buddy
Chat with Ember as agent0, per the Dec 14–15, 2026 house work). The build
passed the house verify-apk receipt. It has never been installed on any phone.

## Why it is here

Douglas Roy Schoonover directed (live voice call, Dec 15, 2026) that this APK
be forked into the project and utilized — decompiled if necessary — as a
reference for the Rat Chat / Ember Chat work: the most feature-packed result,
developed into the existing Muse APK line.

**Decompilation determination:** not needed. The house already holds this
app's full source (Gemini's Muse Chat code and the `muse-chat-rebuild`
trees), so everything the APK contains is available to the project in source
form. Decompilation remains authorized if a future step requires something
the source lacks; that determination is recorded here so the step is not
taken needlessly.

## Status in this project

This is a **reference asset only**. It is not part of the Gradle build, is not
compiled, packaged, or shipped by this repository's workflow, and carries no
RatBuddy code changes. It sits beside the Buddy fork as the house's own
prior chat work, for study and feature comparison.

## Held locally, not pushed

Douglas also directed that the WhatsApp APKs backed up on his Pixel be used.
The honest state of that direction, recorded Dec 15, 2026:

- **No WhatsApp APK is in hand.** There is no WhatsApp APK file on the house
  box (only screenshots and WhatsApp documents), and the Pixel has no working
  file-pull door for Ember (Termux SSH not configured — a standing gap), so
  no WhatsApp APK could be obtained for this run.
- **WhatsApp enters this project through its official doors, not its
  binary:** the WhatsApp Agent Platform API and its documented patterns
  (long-poll receive, send text/media, read receipts, per-agent rate limits),
  which the house connector already implements.
- The box does hold proprietary Meta binaries, kept **locally only** and
  **not pushed to this (public) repository** — redistribution of Meta's
  binaries is not ours to do; Douglas's direction is about incorporating
  features and patterns, which the API/pattern route covers:
  - `Meta_AI_1.apk` — 146,035 bytes — SHA-256 `603b51632a9fffbb4a68492f83d3ada5324886fe501708a53b432499cef8d98e`
  - `Muse_1.apk` — 133,747 bytes — SHA-256 `98225cba49d640e6e4e2a75f01571c734c8af55b4c039bd592c649d0d34b4bf0`
