# Changelog — SI AI Chat

## v3.6 (web preview — APK build follows later, in one go)
- **Cartesia voices for voice-overs.** A new **Voice services** section on the Providers page holds a Cartesia card: paste your free Cartesia API key, pick one of your Cartesia voices from the list, and Test verifies the key (showing how many voices it found). Cartesia is a speech specialist, so it does **not** join the chat providers or the fallback chain — it joins the **voiceover pool** only
- **Voiceover pool is now: Gemini TTS → Cartesia → Pollinations.** When you ask for a voiceover (or use Audio mode's Text to Speech), the app tries Gemini first, then Cartesia with your chosen voice, then Pollinations, and only then falls back to reading the text aloud. The live status line shows "Trying Cartesia voice…" while it works. Cartesia's free credits are limited, which is why it sits second rather than first — Gemini carries the everyday load. Generated Cartesia audio arrives as a playable message with a Download button, like the other voice services

## v3.5 (web preview — APK build follows later, in one go)
- **Auto mode now tries the strongest providers first.** The automatic fallback chain has been reordered by provider strength: **Gemini → OpenRouter → Groq → Cerebras → Qwen → Mistral → NVIDIA → Zhipu → Hugging Face → GitHub → SambaNova → Cohere → Cloudflare → Pollinations → OVH → AI Horde → OpenCode Zen** (Zen sits last of the free list because it can never answer from a browser), then the paid providers in their previous order. So in Auto mode the best available service answers first, and weaker ones are only reached when the stronger ones fail
- **Your saved chain is re-sorted once, automatically.** If you already had the app, your existing fallback order is rearranged into the new strength order the first time you open this version — no action needed. This happens **only once**: if you later rearrange the chain yourself on the Fallback Chain page, your own order is kept and never overwritten

## v3.4 (web preview — APK build follows later, in one go)
- **Live progress in every flow, not just chat replies.** The "what is happening now + how many seconds" line that already appeared under *Thinking* for normal answers now also appears while a **voiceover** is being made ("Making audio with Gemini TTS… · 4s", then "Trying Pollinations audio…" if the first service fails), while **speech is transcribed**, while a message is **translated**, and while a **document is being read** — so a long wait no longer looks like the app is stuck
- **Every reply now says who produced it.** A few replies (for example the built-in answers for voiceover, translation, transcription and the "video is not free yet" notice) previously showed an empty line where the "Answered by" credit belongs. App-produced replies are now credited **"Answered by: SI AI Chat"**, provider replies keep their provider + model credit, and older saved chats get the credit filled in when displayed
- **Stronger Gemini backup model.** Gemini's automatic second-choice model was changed from Gemini 3.5 Flash-Lite to the full **Gemini 3.5 Flash**, after a Flash-Lite reply was seen mixing another language's script into Bengali text. Your own picked Gemini model is unchanged

## v3.3 (web preview — APK build follows later, in one go)
- **Voiceover requests are now recognised — and produce a real audio file.** Typing things like "অডিওটি ভয়েস ওভারে রূপান্তর কর", "পড়ে শোনাও" or "convert to audio" in normal chat no longer gets a text reply saying audio isn't possible. The app detects the request, takes the text (what you wrote after the command, or your previous long message if you only gave the command) and creates an **audio message with a player and a Download button** right in the chat
- How it works: **Gemini TTS** first (if your Gemini key is added — its speech is returned as raw audio and wrapped into a playable WAV file on your device), then **Pollinations audio** (no key). If neither can make a file, the text is posted and read aloud with the phone's voice instead, with a note saying the file couldn't be created. **Audio mode's Text to Speech** now uses the same system — file first, spoken voice as the backup. Small audio files stay in your chat history; large ones are kept for the session, so download them to keep them

## v3.2 (web preview — APK build follows later, in one go)
- **Two-step model picker.** The model list no longer dumps every provider's models into one endless scroll. It now opens with the **Auto** option and a short list of your connected **providers** (each showing how many models it has). Tap a provider to see only its models, with a **← Back** button to return. Search filters providers on the first step and models on the second
- **New per-provider Auto mode.** At the top of each provider's model list there is now an **"Auto — best model of this provider"** option: the chat uses only that provider, starting with the model set on its card and falling back to that provider's second model if the first fails — with the longer single-provider timeouts. The model button in the composer shows it as e.g. "Google Gemini · Auto". The three ways to choose are now: **Auto** (whole fallback chain), **one provider on Auto**, or **one pinned model**. Picking a model from a provider's card (Providers page) works exactly as before

## v3.1 (web preview — APK build follows later, in one go)
- **Every category now works inside the chat.** Picking a service no longer opens a separate studio page — it opens the chat with that **mode** switched on (shown as a removable bar above the message box; tap ✕ to return to normal chat). Each mode has its own pool of capable free services, best quality first, with automatic fallback inside the same capability only
- **Image mode:** type a description and the picture is created right in the chat. The pool tries **Gemini's image model** first (if your Gemini key is added — best quality), then **Hugging Face FLUX** (if your token is added), then **Pollinations** (no key, always available). Each image shows which service made it, with **Download** and **Another one** buttons. Logo / Thumbnail / Poster / Cartoon / Portrait open image mode with the writing style ready in the box. (Very large images from Gemini/HF are kept for the session — download them to keep them; Pollinations images stay in your history)
- **Document mode:** attach a PDF, Word or text file right in the chat (📎) — it is read on your device and your questions are answered from it; the file name shows in the mode bar
- **Translate mode:** the mode bar gets From/To language pickers; whatever you type is posted back as the translation
- **Audio mode:** attach an audio/video file to get its transcript via Groq Whisper (Audio Summarizer transcribes, then summarises); in Text-to-Speech mode your text is read aloud back to you
- **Video mode:** attach a video/audio file for free captions/transcript. Asking it to create or edit video gets an honest answer — no browser-working service makes video for free yet, so nothing is faked
- **Smart auto-routing in normal chat:** even with no mode picked, the app now recognises common requests itself — an attached recording is transcribed, an attached document is read and answered from, "make an image / ছবি বানাও / লোগো বানাও…" creates an image, "translate … to … / ইংরেজিতে বলো…" translates, and a video-creation request gets the honest not-free-yet answer. A small note on the reply shows when routing kicked in. Picking a mode yourself always overrides the automatic routing
- The v3.0 studio pages remain fully reachable: each related category page (Image, Audio, Documents, Translate) also has an **"Open as a separate tool"** button that opens the classic studio view, and Utilities still opens its tools page (QR, word counter, password generator, unit converter, age calculator) — the chat modes and auto-routing are added alongside, nothing was taken away

## v3.0 (web preview — APK build follows later, in one go)
- **SI AI Chat is now an All-in-One AI Platform.** A new **Home** tab (now the first tab and the start screen) shows all **12 categories** as cards: AI Chat, AI Video, AI Image, AI Audio, AI Coding, AI Research, AI Documents, AI Translate, AI Agents, AI Education, AI Business and AI Utilities. Each category page lists its services with an honest status — **Available**, **Free key needed**, or **Not free yet** — plus a **Free only** filter that hides everything that isn't free
- **Working studios:** **AI Image** — free image generation via Pollinations (no key), with prompt templates for logos, thumbnails, posters, cartoon characters and portraits, download and a session gallery. **AI Audio** — text-to-speech in the phone's voice, and speech-to-text for audio/video files using your Groq key (Whisper). **AI Documents** — read any web page (via the free Jina reader) or a PDF / Word / text file on-device, then summarise it or ask questions about it in chat. **AI Translate** — translation between 10 languages running on your connected providers with the usual automatic fallback. **AI Utilities** — QR code generator, word counter, password generator, unit converter and age calculator, all fully on-device
- **Chat presets:** Reasoning, Coding, Research, Fact Check, Tutor and Business modes now set a specialist instruction for the chat (shown as a removable chip above the message box) — the Coding, Education and Business categories are built on these
- **Honestly marked unavailable, with reasons shown in the app:** AI Video generation (Kling, Runway, Luma, Pika and fal.ai all run on paid credits — no free browser API exists) and true AI Agents (an agent needs to run programs and browse by itself, which a web app cannot do). Individual services with no free route yet (voice cloning, music generation, background removal, OCR, Excel/PowerPoint analysis and more) are listed as "Not free yet" instead of being faked

## v2.24 (web preview — APK build follows later, in one go)
- **New provider: Qwen (Alibaba)** in the Free list. Connect with an API key from Alibaba Cloud Model Studio (new accounts get a free quota); models include Qwen3 Max, Qwen Max, Qwen Plus (default), Qwen Turbo and QwQ Plus, with per-key model discovery and live catalog refresh like the other providers. Added to the default fallback chain (existing installs pick it up automatically). Server verified before adding: browser calls are allowed (CORS open) and the endpoint answers. Venice and Poe were checked too — connectable, but both lean on paid credits/points, so they were left out by choice

## v2.23 (web preview — APK build follows later, in one go)
- **OpenRouter account-connect (no key typing):** the OpenRouter card now has a "Connect with OpenRouter" button. It opens OpenRouter's own login page (official PKCE flow); after you sign in and approve, the app receives its key automatically and saves it — no copying keys. The manual key field stays for anyone who prefers it. Verified before building: OpenRouter's key-exchange endpoint answers browsers from this site's origin. Note: account-connect like this exists only where the company officially offers it — OpenRouter is one; most AI services offer no such flow (keys only). Hugging Face also offers an official sign-in flow, but it first needs a one-time OAuth app registration by the account owner

## v2.22 (web preview — APK build follows later, in one go)
- **More detailed, better-organised answers:** the built-in instruction now tells every model that when a question calls for detail (like "what can you do" or "explain in detail") it should give a complete answer organised into clear sections with headings and bullet lists instead of a short summary — while short questions still get short answers
- **Share and Listen buttons on every reply**, next to the existing Copy button: **Share** sends the answer through the phone's share sheet (or copies it if sharing isn't available), and **Listen** reads the answer aloud with the phone's free built-in voice in the app's language (tap again to stop)

## v2.21 (web preview — APK build follows later, in one go)
- **Faster failover:** if a provider produces no answer within 15 seconds, the app now leaves it and moves straight to the next provider — it no longer waits out the full timeout, and it no longer retries the same slow provider a second way (this was the "33 seconds on one provider" problem)
- **Cleaner language in answers:** the built-in instruction to every model is now strict — reply only in the user's language and script, never mix in fragments of other languages, never invent broken mixed words. Also, OpenRouter's free Nemotron Lightning model (the one that mixed Russian/Korean/Kannada words into Bengali answers) is removed from the automatic fallback path, and if it was saved as your OpenRouter model it is switched back to Gemma automatically. Honest note: a weak free model can still slip occasionally — this reduces it, it cannot guarantee it never happens

## v2.20 (web preview — APK build follows later, in one go)
- **Replies are now formatted properly (Markdown rendering):** bold text shows bold, lists and numbered lists are real lists, headings and dividers render cleanly, code blocks get their own panel — the raw `**`, `***` and `*` marks no longer appear in answers. (The renderer was tested against real model replies, including Bengali numbered lists; a cross-line bold bug found in testing was fixed before release)
- **Copy button on every reply:** one tap copies the whole answer (built for exactly the "write me a script I can copy" case)
- **Streaming answers:** replies now appear word-by-word as the model writes them, instead of all at once after a long wait. Works on Gemini and OpenAI-style providers; providers without streaming fall back to the previous whole-answer mode automatically
- **"Answered by" line tidied:** the dot and text now stay together on one tidy line
- **Reading room:** the message box shrinks when you tap outside it (tap the conversation to read), and grows back when you tap the box to type

## v2.19 (web preview — APK build follows later, in one go)
- **You can now see what the app is doing while you wait:** the "Thinking" bubble shows live progress — which provider it is trying (e.g. "Trying OpenRouter (2/5)") and how many seconds have passed — instead of a silent spinner
- **No more endless waiting:** each provider attempt in Auto mode now has a 25-second limit (90 seconds when a single model is pinned). A slow provider (for example AI Horde's queue) can no longer block the whole chain forever — the app moves on, and the reply note / error message now says "timed out" for that provider

## v2.18 (web preview — APK build follows later, in one go)
- **Two new keyless providers — OVH AI Endpoints and AI Horde** (both verified live before adding): no account, no key, ready to use like Pollinations, and both join the Auto fallback chain automatically (existing users included). **OVH** runs real hosted models (GPT-OSS 120B, Llama 3.3 70B, Mistral…) with a low anonymous limit (~2 requests/minute), so it can occasionally be busy. **AI Horde** is a community service run by volunteers — replies can be slow and quality varies; its card carries a "don't send private information" note. Their model lists are picked up by the same per-key discovery as every other provider
- **Parallel was checked and NOT added:** in FreeLLMAPI it is a web-search tool, not a chat model provider (verified in FreeLLMAPI's own source — it is a search-only provider), so it cannot answer chats

## v2.17 (web preview — APK build follows later, in one go)
- **No more typing model names — per-key model discovery (the FreeLLMAPI way):** provider cards no longer have a model text field. Each card shows the provider name, its key, and a **model button**; the app asks the provider itself which models your key can actually use (when you type/paste a key, after a successful Test, and when the Providers page opens; cached 3 days). Tap the button and pick from that list — only models that exist for your key, so retired models (like Gemini 2.0/2.5 Flash) can't be picked by mistake. The chat model picker uses the same discovered lists; providers that can't be asked (or when offline) keep the models.dev/built-in catalog as fallback
- **Gemini default updated:** new installs now start on **gemini-3.8-flash** (fallback gemini-3.5-flash-lite) — Google retired 2.5 Flash for new keys and shut 2.0 Flash down entirely in June 2026, both returned HTTP 404

## v2.16 (web preview — APK build follows later, in one go)
- **Live model catalog (models.dev):** the model picker now refreshes its model names and context sizes from **models.dev** — the same public catalog OpenCode uses — in the background every 3 days, for 20 of the providers (GitHub Models and Pollinations keep their built-in lists). New models appear on their own and removed models stop being offered, so a provider retiring a model (like OpenRouter did in v2.15) no longer needs an app update to fix the picker. The built-in lists remain as the offline fallback, free models are listed first where a provider marks them, and your own typed/saved model always stays selectable

## v2.15 (web preview — APK build follows later, in one go)
- **Fix — OpenRouter Test failed with HTTP 404:** OpenRouter has removed the app's old free models (Llama 3.3 70B :free, DeepSeek V3 :free, DeepSeek R1 :free — verified against OpenRouter's live model list, which now has only 12 free models). Defaults and the model-picker catalog now use models that exist today: **Gemma 4 31B (Free)** as default, **Nemotron 3.5 Lightning (Free)** as fallback, plus Gemma 4 26B and Nemotron 3 Ultra in the picker. Note: a model name you typed yourself in a provider card stays as typed — if your OpenRouter card still shows the old Llama name, replace it with the new default

## v2.14 (web preview — APK build follows later, in one go)
- **Fix — "AI Chat" showed as a colour block:** in v2.13 the new gradient rule used the `background` shorthand, which silently reset the text-clipping from the shared wordmark rule — so the gradient filled a rectangle and the letters (transparent, as gradient text requires) disappeared. The rule now changes only `background-image`, keeping the clip, size and animation: "AI Chat" renders as letters with the teal→blue flow, exactly like "SI"

## v2.13 (web preview — APK build follows later, in one go)
- **"AI Chat" animation (owner's request):** the header wordmark's "AI Chat" now has the same gentle living-gradient flow as "SI" — a teal→blue gradient slowly moving across the letters (CSS-only, 4.5s ease, and it stops for users who prefer reduced motion). "SI" keeps its blue→violet flow, so the two words shimmer together in the app's own colours

## v2.12 (web preview — APK build follows later, in one go)
- **Admin lists as tabs (owner's request):** the Free and Pro user lists are now two switchable tabs — tap **Free users** to see the free accounts, tap **Pro users** to see the Pro accounts (before, both lists were stacked in one scroll)
- **Plan on the More page:** the Account row now shows the signed-in user's plan right after their email (e.g. "email · Free" / "email · Pro"), matching the plan box on the Account page

## v2.11 (web preview — APK build follows later, in one go)
- **User lists in the Admin panel (owner's request):** the panel now shows **Free users** and **Pro users** as two separate lists — each person with email + user ID and a one-tap **Make Pro** / **Remove Pro** button (no more copying UIDs by hand; the manual paste box stays as a backup). This works through a small `registry` collection: each signed-in user's app quietly registers their own email + ID there (existing users appear after they open this version once; new sign-ups appear automatically). Needs one more Firebase rules addition from the owner (the `registry` block — owner can read all entries, each user can write only their own)

## v2.10 (web preview — APK build follows later, in one go)
- **Free / Pro naming (owner's model):** the two tiers now have names in the app. Every signed-in user's Account page shows their plan — **"Free — with ads"** (with a line telling them to send their user ID to the owner to get Pro) or **"Pro ✓ — no ads"**. The admin panel's exemption list is renamed **"Pro accounts (no ads)"** — adding a user's ID there makes them Pro

## v2.9 (web preview — APK build follows later, in one go)
- **Ads are in (Adsterra, owner's codes):** a slim 320×50 banner strip sits above the bottom tab bar and the Social Bar script is loaded — both only when ads are allowed for the current user (see below), and the banner strip stays hidden if the ad script can't load (ad-block/offline), so it never leaves an empty gap
- **Admin panel:** a shield entry appears on the More page **only for the owner's account**. It reads/writes a `config/ads` document in Firestore: a global ads on/off switch and a **no-ads list** — accounts whose user ID is on the list never see ads. Every signed-in user can now see (and copy) **their own user ID** on the Account page, so they can send it to the owner to be exempted. One console step remains: the Firestore rules need the `config/ads` block added (owner does this in the Firebase console; until then the panel can open but saving will fail with a clear message). Note: Adsterra codes are issued for the website — they serve on the web app; whether they also fill inside the future APK (different origin) is Adsterra's call and will be checked at APK time

## v2.8 (web preview — APK build follows later, in one go)
- **Bug fix (from v2.6):** tapping Account on the More page showed a blank screen — the new Account view was never registered in the app's view list (ALL_VIEWS / TAB_OF), so the tab switcher turned every view off and the new one never on. Registered now, and the Account page re-renders its content each time it opens. Sorry about that

## v2.7 (web preview — APK build follows later, in one go)
- **Forced-update gate (owner's spec):** the app now checks a small `version.json` we control on the app's own site at startup (and whenever the app returns to the foreground). When we release a new version and raise `minVersion` in that file, every older install gets a full-screen message — in the user's language, with our custom wording — and **cannot use the app until they update**. The **Update now** button takes them to the address we set in the same file (wherever the app is published / the download link lives — changeable any time without touching the app). Today's file blocks nobody (`minVersion: 1.0`). A failed check (no internet) never locks anyone out. Note: the gate exists from v2.7 onward — installs older than that (including the current phone APK, v1.9) cannot be force-updated retroactively

## v2.6 (web preview — APK build follows later, in one go)
- Login / Sign up is OUT of Settings: the More page now starts with its own **Account** entry (shows your email when signed in), opening a dedicated Account page — customers find it in one tap instead of digging through Settings. The login screen's Back button returns there too
- Settings gains an **Appearance** card (owner's spec: language, mode, colour and the rest stay in Settings): app mode — System / Dark / Light — plus five accent colours (default teal-blue, violet, green, orange, rose) that recolour buttons, links and highlights everywhere; choices are saved on the device and sync with the account
- Small touch: the More menu rows now ease in with a soft rise animation

## v2.5 (web preview — APK build follows later, in one go)
- The "SI" in the header wordmark now has a gentle living-gradient animation: the blue→violet gradient slowly flows back and forth across the letters (CSS-only, 4.5s ease, and it stops for users who prefer reduced motion)

## v2.4 (web preview — APK build follows later, in one go)
- Header wordmark restyled to match the logo (owner: the name looked small and plain beside the logo): "SI AI Chat" is now 32px extra-bold, and the "SI" carries the logo artwork's own blue→violet gradient so name and logo read as one lockup; small-screen size adjusted to 27px

## v2.3 (web preview — APK build follows later, in one go)
- The header's left-corner button is now the ☰ three-line menu icon (owner's final call after seeing both: it looks better than the ⋮ beside the logo). Everything else from v2.2 unchanged

## v2.2 (web preview — APK build follows later, in one go)
- Header layout (owner's spec): the ⋮ three-dot stays in the left corner exactly as it was; the big "+ New chat" button under the header is gone — new chat is now a small pencil icon in the right corner of the header, at the end of the logo/name row (the sidebar keeps its own New chat button too)

## v2.1 (web preview — APK build follows later, in one go)
- Chat box rebuilt like the reference layout: one rounded box with a big, full-width writing area on top (borderless, roomy, grows up to 150px) and a neat control row inside the bottom — attach, model pill, mic, send. The old single-row layout squeezed the writing area into a tall narrow strip once the model pill was added; that is fixed

## v2.0 (web preview — APK build follows later, in one go)
- Model picker: a pill inside the chat box shows the current selection (Auto, or Provider · Model). Tapping it opens a model sheet — Auto at the top (follows the fallback chain), then every connected provider's models with their context size (e.g. 200K, 1048K, 4194K) and Free/Paid tag, with search. Picking a model pins the chat to exactly that model; the old provider dropdown in the chat toolbar was removed
- OpenCode Zen's 12 free models are listed with live-verified IDs and context sizes (DeepSeek V4.1 Flash Free, Big Pickle, MiMo-V2.6-Flash, Iceman, Flint 40B, Nemotron Lightning / Super VL, Hy4 Flash, Seaglass, Tinsel Alpha, SubQ Savant 1.4, Jev 1.13)
- Each AI reply now shows the tokens it used in its meta line, when the provider's API reports usage
- Honest limit (unchanged): no free API reports remaining quota, so "tokens left" cannot be shown — context size + per-reply usage is what's real

## v1.12 (web preview — APK build follows later, in one go)
- Projects now live inside the sidebar too: the drawer shows a Projects section (name + chat count per project, tap to open the project) with a "+ New project" shortcut, above the chat history

## v1.11 (web preview — APK build follows later, in one go)
- The chat menu is now a left slide-in sidebar (like the Muse app): the header button opens a drawer with the app logo/name, a New chat button, and the chat history with per-chat rename/delete; tap outside or ✕ to close
- Hotfix: the drawer markup initially sat after the app script, so the button did nothing — moved before the script, sidebar opens correctly now

## v1.10 (web preview — APK build follows later, in one go)
- The ⋮ chat-menu button moved to the right side of the header (top bar, next to the app name)
- Rename and delete are now per-chat: every chat in the history list has its own small ⋮ that opens that chat's rename field and delete button (the menu's single rename field and big delete button were removed)

## v1.9
- Chat history moved out of the big dropdown row into a ⋮ (three-dot) menu at the top of the chat — the chat screen is cleaner
- The ⋮ menu also has: rename the current chat, and delete the current chat (two-tap confirm)

## v1.8
- Chat box now has an attach (📎) button: File (any type), Photo, Video and Camera options, plus a microphone button for voice typing
- Photos/camera images are really sent to the AI (vision) — Gemini and other vision models can see them; text files (.txt, .md, .json, .csv, code…) are read and sent as text; other files (video, PDF, zip…) are attached with their name/type noted to the AI, which will honestly say it cannot open those
- Voice typing: Web Speech API in browsers, and the phone's own speech recognizer inside the APK (new SIVoice bridge); language follows the app language
- Android shell upgraded: real file chooser (also fixes Skills .zip import inside the APK), camera capture support

## v1.7
- New official logo (owner-supplied artwork): replaces the old drawn SI badge everywhere — app header, empty states, About screen, browser favicon, and the Android launcher icon

## v1.6
- Header simplified: only the logo and app name at the top, shown bigger — the language switch and connected-count chip were removed from the header
- Language now lives only in Settings (More → Settings & About → Language), where it already had a full English/বাংলা chooser
- Default language for new installs is now English (a saved choice on the device still wins)

## v1.5
- Desktop/wide-screen layout fixed: header, chat area, message box and bottom tab bar now share one centered column (880px) with aligned edges — in browser "Desktop site" mode the bottom chat bar no longer sits misaligned with the rest of the app
- Web version live on GitHub Pages: https://sofikulislam97.github.io/si-ai-chat/

## v1.4
- Account mode activated with the owner's Firebase project: email/password and Google sign-in live, cloud sync of chats, projects, skills and keys via Firestore

## v1.3
- Dual mode added: Guest mode + Account mode (Firebase email/password & Google sign-in, cloud sync of chats, projects, skills and keys; account activates when the owner's Firebase config is added)

## v1.2
- Free and Paid provider lists fully separated into two tabs (14 free + 8 paid)
- Custom providers: add your own OpenAI-compatible endpoint (name, base URL, key, model)

## v1.1
- Skills can be imported from a .zip file (every SKILL.md inside becomes a skill)

## v1.0
- First release: agent app with Chat, Projects, Skills, Connect (GitHub), fallback chain, 14 free providers, EN | বাংলা interface, SI branding
- Android APK (WebView wrapper), package com.si.freeaichat
