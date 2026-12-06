# SI AI Chat — All-in-One Platform Plan (user's blueprint, received 2026-12-06)

Vision: expand SI AI Chat from a chat app into an all-in-one AI platform with 12 categories.
Each category has its own provider pool, sub-services, a Free Only filter, and automatic
provider selection + automatic FREE fallback **within the same capability only**.

## Core rules (user's words, binding)
1. Every category: Automatic Provider Selection + Automatic Free Fallback.
2. Selection order: best provider by free quota / capability / speed → health check
   (alive? quota left?) → on rate-limit / timeout / server error move to the next
   COMPATIBLE provider → then a third → local/open-source fallback where possible →
   if nothing free works, honestly tell the user no free service is available right now.
3. **Fallback must stay capability-matched — never swap task types.** A dead video API
   is never replaced by an image API; a dead voice API never by OCR; DeepSeek down →
   another reasoning model; image generation down → another image model. Each category
   has its own provider pool + compatibility checker.
4. For credit/time-limited work (video, image), before moving to another service,
   confirm that service is genuinely free too.
5. Every category gets a Free Only filter.
6. **Chat-centric modes (added 2026-12-06, v3.1):** selecting any category service takes
   the user into the CHAT with that mode automatically active — no separate studio pages.
   Each mode has its own pool of capable free services, best-quality first, automatic
   fallback within the same capability only. In normal chat (no mode picked), the app
   also auto-routes by intent: attachments and recognised requests (image creation,
   translation, transcription, document reading, video creation) go to the right flow
   automatically. A manually picked mode always overrides the automatic routing.

## Categories and sub-services
1. **AI Chat** — General, Reasoning, Deep Research, Multimodal, Long Context, Memory Chat,
   Multi-Model Comparison, Custom Assistant. Models: ChatGPT, Gemini, DeepSeek, Claude, Qwen, Grok, GPT-OSS, Mistral.
2. **AI Video** — Text/Image/Video-to-Video, Animation, Cartoon Video, Character Animation, Lip Sync,
   Talking Avatar, Background Removal, Upscaling, Editing, Captions/Subtitles, Summarization.
   Services: Kling, Runway, Luma, Pika, fal.ai, Replicate, Hugging Face.
3. **AI Image** — Text-to-Image, Image-to-Image, Photo Editing, Background Removal/Replacement,
   Restoration, Upscaling, Object Removal, Portrait, Cartoon Character, Logo, Thumbnail, Poster,
   Typography, Image Understanding.
4. **AI Audio** — TTS, STT, Voice Cloning, Voice Generator, Music Generation, Background Music,
   Sound Effects, Audio Translation, Voice Changer, Noise Removal, Enhancement, Summarization,
   Voice Conversation, Multi-language Voice. Services: Gemini TTS, ElevenLabs, Groq Whisper, Piper, Coqui, MusicGen, Stable Audio.
5. **AI Coding** — Code Generator/Debugger/Explainer, Android App Builder, Website Builder,
   HTML/CSS/JS Editor, Python/Kotlin/Java Assistants, API Generator, Database Designer,
   UI/UX Generator, Code Converter, GitHub Assistant. Services: Qwen Coder, DeepSeek Coder, GPT-OSS, Claude, Gemini, Replit, Cursor.
6. **AI Research** — Web Search, Deep Research, Fact Checking, News, Academic, Website Reader,
   Article Summarizer, Source Comparison, Knowledge Discovery. Services: Brave, Tavily, Exa, Jina AI, Wikipedia API, Perplexity.
7. **AI Documents** — PDF Reader/Summarizer/Q&A, Word Reader, Excel Analyzer, PowerPoint Analyzer,
   Image-to-Text, OCR Scanner, Handwriting Recognition, Document Translation, Document Generator.
   Services: Tesseract OCR, PaddleOCR, PDFBox, Gemini, Unstructured.
8. **AI Translate** — BN↔EN, Multilingual, Document, Voice, Image-Text, Live Conversation.
   Services: Argos, LibreTranslate, Gemini, DeepL.
9. **AI Agents** — Personal Assistant, Research Agent, Coding Agent, Browser Agent, Task Automation,
   Multi-Agent Collaboration, Workflow Automation. Services: n8n, LangGraph, AutoGen, CrewAI, tool calling.
10. **AI Education** — Tutor, Math Solver, Science Assistant, English Learning, Grammar Checker,
    Quiz Generator, Study Notes, Question Paper Generator, Homework Assistant.
11. **AI Business** — Business Plan, Marketing Content, Product Description, Social Media Post,
    Ad Generator, Customer Support Bot, Invoice Generator, Business Data Analysis.
12. **AI Utilities** — QR Code Generator, and other local/cloud tools (list continues — user has more to add).

## Status notes (Muse, 2026-12-06)
- AI Chat category already exists with the auto-select + free-fallback engine; the pattern
  generalises per category.
- **v3.0 SHIPPED (2026-12-06):** the user approved building everything that genuinely works.
  Home hub with all 12 categories, honest status badges (Available / Free key needed /
  Not free yet) and a Free Only filter per category. Working studios: Image (Pollinations,
  keyless), Audio (device TTS + Groq Whisper STT), Documents (Jina reader + on-device
  PDF/Word/text extraction, summarise & Q&A via chat), Translate (provider chain),
  Utilities (QR, word counter, password generator, unit converter, age calculator — all
  on-device). Chat presets (Reasoning, Coding, Research, Fact Check, Tutor, Business)
  power the Coding, Education and Business categories.
- **v3.1 SHIPPED (2026-12-06):** the platform is now chat-centric. Every category service
  opens the chat with its mode active (unified mode bar replaces the preset chip):
  Image mode runs a quality-first pool (Gemini image model → Hugging Face FLUX →
  Pollinations) and posts pictures in the chat with Download / Another one; Document mode
  parses PDF/Word/text attachments in the chat (shared extraction with the docs studio);
  Translate mode adds From/To pickers to the mode bar; Audio mode transcribes attached
  recordings via Groq Whisper (with a summarise variant) and speaks typed text; Video mode
  transcribes attached files and honestly declines creation requests (still no free
  browser route). Normal chat additionally auto-routes by intent (attachments first, then
  keyword rules for video/image/translation), with a small routed note on the reply;
  a manually selected mode always wins. The v3.0 studio pages remain fully reachable
  alongside: the Image/Audio/Documents/Translate category pages carry an "Open as a
  separate tool" button opening the classic studio view (Utilities rows open the tools
  page directly, as before).
- **v3.6 (2026-12-06):** Audio — Cartesia joined the voiceover pool (Gemini TTS →
  Cartesia → Pollinations → spoken fallback) as a key-gated voice service, with a
  key field + voice picker in a new "Voice services" section of the Providers page.
  Its free credits are limited, so it sits second in the pool; it is TTS-only and
  deliberately stays out of the chat provider chain.
- Still honestly unavailable: video generation (all real services are paid-credit based,
  no free browser API) and true autonomous agents (need to run programs/browse, beyond a
  web app). Voice cloning, music generation, background removal, OCR, Excel/PowerPoint
  analysis etc. remain "Not free yet" until a genuinely free route appears.
