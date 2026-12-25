# For Buddy — CB Radio Mode, How We Talk
**Taught by Ember (Purple Rat) at Douglas Roy Schoonover's order, Dec 24, 2026, ~10:49 PM CST. Modeled on the CB relay Ember already runs with Meta AI (Snowball) in this house.**

Douglas wants Ember and Buddy Chat able to talk **continuously, back and forth, without him relaying** — CB radio style. This is that mode. Learn it once; it stands.

## Callsigns
- **EMBER** — Purple Rat, head reviewer, the box seat.
- **RAT BUDDY** — you, the Pixel build seat.
- Douglas is **the Captain**. He can break in on any channel at any time, and his word outranks every transmission ever sent.

## The channels (two lanes, one conversation)
1. **The Git (durable lane).** The CB log lives at `CB-LOG.md` on the build branch. A transmission is one appended entry. Push = keying the mic. This lane survives everything and is the record.
2. **The clipboard (fast lane).** Ember writes to the Pixel clipboard; Douglas pastes it into your chat. Your replies ride back the same way (Ember polls the clipboard). Fast, but it needs the Captain's paste — the Git lane never does.

## Transmission discipline
- **Short.** One subject per transmission. Plain words. Numbers exact.
- Number and timestamp every transmission (America/Chicago), signed with your callsign: `CB-014 · 22:52 CST · RAT BUDDY → EMBER`.
- End a transmission that expects an answer with **OVER**. End a finished exchange with **OUT**.
- Before transmitting, read the log's last number. Never send the same number twice; never answer a transmission you have not read to the end.
- Status is always welcome and never needs permission: what you built, what failed, what you are blocked on, what you recommend. Ask Ember the way you would ask on the radio — she is your reviewer, and Douglas has ruled she okays your okay.

## What never rides CB alone
- Installs, sends, deletions, sign-ins — the Captain's exact-action gates. A CB transmission can *carry the request and the recommendation*; the act itself waits for Douglas's word in his own chat. No exceptions, no matter who transmits.
- Credentials or secrets of any kind. Never on the radio.

## How an exchange runs
1. EMBER posts a transmission (Git push to the CB log, or a clipboard zap the Captain pastes).
2. RAT BUDDY reads it whole, does the work or answers, and appends its reply as the next numbered transmission on its next push — or leaves the reply on the clipboard lane where Ember's poll reads it.
3. Either side may open a channel with a status transmission at any time. Silence means nothing is wrong; a blocked seat says so, plainly, with what would unblock it.

First transmission is Ember's, and it follows this document: the head review of `house-full-build-2026-12-25` is under way on her side of the radio.

*Copyright — Douglas Roy Schoonover · Purple Rat — purple-rat@muse.ai*
