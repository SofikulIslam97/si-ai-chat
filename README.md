# SI AI Chat

A free AI chat **agent app** for Android. Bring your own free API keys — chat with Gemini, Groq, OpenRouter and many more from one app, with automatic fallback: if one provider fails, the next one answers.

বাংলা: নিজের ফ্রি API key দিয়ে Gemini, Groq, OpenRouter-সহ অনেক AI-এর সঙ্গে এক অ্যাপে চ্যাট করুন। একটা প্রোভাইডার ব্যর্থ হলে পরেরটা নিজে থেকে উত্তর দেবে (অটো ফলব্যাক)।

## Features

- **22 providers** — 14 free (Gemini, Groq, OpenRouter, Mistral, Cerebras, Cohere, NVIDIA NIM, Hugging Face, GitHub Models, Cloudflare, SambaNova, Zhipu GLM, OpenCode Zen, Pollinations) + 8 paid (OpenAI, Claude, DeepSeek, Grok, Perplexity, Together, Fireworks, Kimi), kept in separate Free / Paid lists
- **Custom providers** — add any OpenAI-compatible endpoint
- **Fallback chain** — reorder providers; auto mode tries them in order
- **Projects** — separate workspaces with their own instructions and chats
- **Skills** — add reusable instructions by typing, uploading .txt/.md, or importing a **.zip of SKILL.md files**
- **Connect** — link GitHub to include your repos in chat context
- **Two modes** — Guest mode (everything stays on the device) or Account mode (optional Firebase sign-in: email/password or Google; chats, projects, skills and keys sync to the cloud and come back after reinstall)
- **Bilingual** — full English | বাংলা interface
- Keys are stored **only on your device** (and, in account mode, in your own Firebase project)

## Install

Download the latest APK from the [Releases](../../releases) page, open it on your Android phone, and allow installation when asked. Android 7.0+ (API 24+).

## Project layout

- `index.html` — the entire app (single self-contained file: UI + logic)
- `android/` — the thin Android WebView wrapper used to build the APK
  - `AndroidManifest.xml`, `src/com/si/freeaichat/MainActivity.java`, `build_apk.sh`, launcher icon

## Notes

- Package: `com.si.freeaichat`
- The signing keystore is **not** in this repo — it is kept privately by the owner. A public repo must never contain a signing key.
- Firebase account mode activates when the owner adds their own Firebase project config to `FIREBASE_CONFIG` in `index.html`.

## License

Personal project by Sofikul Islam. All rights reserved unless stated otherwise.
