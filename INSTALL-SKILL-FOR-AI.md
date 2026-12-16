# Install the Basic-Ads Agent Skill

The [Basic-Ads Agent Skill](skills/basic-ads/SKILL.md) provides AI assistants with guidance for integrating and troubleshooting this library. It contains instructions only; it does not install Basic-Ads or its platform SDK dependencies in your app. Review the skill before importing it, and follow the instructions for your AI tool below.

The skill folder is [`skills/basic-ads`](skills/basic-ads/), and the public GitHub URL is <https://github.com/LexiLabs-App/basic-ads/tree/main/skills/basic-ads>. Some products import the folder or repository directly; others require you to copy it into a specific skills directory.

For tools that require a ZIP, clone the repository and create an archive containing the skill folder:

```bash
git clone --depth 1 https://github.com/LexiLabs-App/basic-ads.git
(cd basic-ads/skills && zip -r basic-ads-skill.zip basic-ads)
(cd basic-ads/skills/basic-ads && zip -r ../../basic-ads-skill-root.zip SKILL.md references)
```

This creates `basic-ads-skill.zip` with the skill folder included and `basic-ads-skill-root.zip` with `SKILL.md` and its `references/` folder at the archive root.

## Base44

1. Prepare a ZIP with `SKILL.md` at the archive root using the second command above.
2. In Base44, open your workspace name → **Settings** → **Build tools** → **Skills** → **Add skill** → **Upload skill file**.
3. Upload the ZIP, choose **Personal** or **Workspace** scope, review the skill, and add it. Workspace-wide skills require the appropriate owner or admin permissions.

See [Base44 workspace skills](https://docs.base44.com/documentation/using-your-workspaces/adding-workspace-skills).

## Bolt

1. Open the **Skills library** for a workspace or the **Skills** page for a project.
2. Choose **Add skill** → **From GitHub**.
3. Enter `https://github.com/LexiLabs-App/basic-ads` as the repository, select `basic-ads`, and click **Create**. You can also import the skill from a `.md` or `.zip` file.

See [Bolt skills](https://support.bolt.new/building/skills).

## ChatGPT

1. Open **Skills** and select **Add** (or **Create**) → **Upload from your computer**.
2. Select `basic-ads-skill.zip` created by the first command above, then complete any review and enable the uploaded skill.

Skill uploads are available only to eligible accounts and may be restricted by workspace settings. See [Skills in ChatGPT](https://help.openai.com/en/articles/20001066-skills-in-chatgpt).

## Claude

1. With **Code execution and file creation** enabled, open **Customize** → **Skills**.
2. Select **+** → **Create skill** → **Upload a skill**, then choose `basic-ads-skill.zip` created by the first command above.
3. Enable the skill in your skills list.

See [Use skills in Claude](https://support.anthropic.com/en/articles/12512180-using-skills-in-claude).

## Claude Code

Copy the whole `basic-ads` skill folder into your project at `.claude/skills/basic-ads/` (so the file is `.claude/skills/basic-ads/SKILL.md`). For a user-wide installation, place it at `~/.claude/skills/basic-ads/` instead. Start or resume Claude Code in the project; the skill is available when its description matches the task.

See [Extend Claude Code with skills](https://docs.anthropic.com/en/docs/claude-code/skills).

## Cursor

Copy the whole `basic-ads` skill folder into your project at `.cursor/skills/basic-ads/` (so the file is `.cursor/skills/basic-ads/SKILL.md`). Cursor discovers skills in this directory when it opens the project.

See [Cursor Agent Skills](https://cursor.com/docs/context/skills).

## Gemini

In the Gemini web app, open **Customize** → **Skills** → **Create** → **Upload**. Select the `skills/basic-ads` folder or upload `basic-ads-skill-root.zip` created by the second command above, review the skill, and create it. The upload feature is currently documented for the Gemini web app.

See [Transfer skills from other platforms to Gemini Apps](https://support.google.com/gemini/answer/18977944?hl=en).

## GitHub Copilot

For a repository-specific installation, copy the whole `basic-ads` skill folder into `.github/skills/basic-ads/` (so the file is `.github/skills/basic-ads/SKILL.md`). Copilot also supports project skills in `.agents/skills/` and `.claude/skills/`. Commit the folder to share it with collaborators.

See [Add skills to GitHub Copilot](https://docs.github.com/copilot/how-tos/copilot-on-github/customize-copilot/customize-cloud-agent/add-skills).

## Junie

Copy the whole `basic-ads` skill folder into your project at `.junie/skills/basic-ads/` (so the file is `.junie/skills/basic-ads/SKILL.md`). Junie can also use its user-level skills directory at `~/.junie/skills/basic-ads/`. In Junie CLI, use `/skills` to confirm that the skill was discovered and enable it if needed.

See [Junie agent skills](https://junie.jetbrains.com/docs/agent-skills.html).

## Lovable

1. Open **Workspace settings** → **Skills** → **Add** → **Import from GitHub**.
2. Import <https://github.com/LexiLabs-App/basic-ads/tree/main/skills/basic-ads>. The repository must be public.

Alternatively, upload a ZIP containing the skill folder. See [Lovable skills](https://docs.lovable.dev/features/skills).

## Replit

Copy the whole `basic-ads` skill folder into your project at `.agents/skills/basic-ads/` (so the file is `.agents/skills/basic-ads/SKILL.md`). Replit Agent discovers project skills there; use the **Skills** pane to manage or confirm the installation.

See [Use Agent Skills in Replit](https://docs.replit.com/build/use-agent-skills).

## v0

v0’s published documentation does not currently describe automatic `SKILL.md` discovery or a skill-import feature. Import or connect your GitHub project in v0, then ask it to read `skills/basic-ads/SKILL.md` and follow it before working on the project. See [v0 FAQs](https://vercel.com/docs/v0/faqs) for importing an existing GitHub codebase.