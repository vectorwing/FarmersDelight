# Contributing

Farmer's Delight accepts code contributions from the community. If you'd like to contribute, make sure to read this document, as it details how the repository works and what guidelines we follow.

**The project's current base branch is `1.21`**, the oldest currently supported version. All contributions depart from here, and are ported to the next versions afterwards.

## AI Policy

**This project is not accepting AI-assisted code contributions.**

While I understand that AI services are powerful tools with great potential for productivity, I have personal grievances with how the current mainstream models are being managed by their respective corporations, together with the impact this technology is having on the industry and open source communities, so I'm not interested in supporting them. I don't judge those who use it in moderation for their projects and workflows, but I prefer keeping it away from my projects as it currently stands.

I ask contributors to understand and respect this stance if interested in contributing to Farmer's Delight. Thank you! :pray:

## Branches

Here's a quick overview on how this project uses branches:
- **Main branches** are based on the supported Minecraft version: `1.21`, `26.1` and so on;
- **Patches** (0.0.x) are usually committed directly to main branches, due to their non-breaking nature;
- `update-<mc_version>/<minor_version>`: When a **minor version** (0.x.0) is being worked on, all of its features will be merged onto a branch under this format. The branch will be merged on its respective main branch once the update is complete and tested;
- `feature-<mc_version>/<feature_name>`: Isolated features to minor versions get their own branches. Those are merged in their respective `update` branches;
- `meta/<branch_name>`: Changes to the repository itself. Things related to documentation, GitHub or Gradle, or which do not pertain to the mod's content.

An example of how the branch tree may look like:

```
- 1.20
- 1.21
	- update-1.21/1.4
	- feature-1.21/new-blocks
	- feature-1.21/farming-mechanic
- 26.1
- meta/bug-report-template
```

## Code Contributions

First of all, thank you for helping improve my mod! I am always looking for suggestions and proposals regarding code, and many of the mod's features were thanks to contributions such as these. You will be credited for your help on the mod's changelog.

Here are some guidelines for making pull requests to the project:
- Please give your pull request a **descriptive title**, and describe your pull request in sufficient detail, pointing out every relevant change being done, and the reasons why;
	- If the changes involve **optimization**, I suggest running a profiler and linking its results on the description, to demonstrate the impact of your change;
- Make sure to start your work from the project's current **base branch**. Any versions prior to the specified branch are no longer supported, and your PR may be closed;
  - If your contribution is **specific to a later version**, feel free to open your PR to its branch directly, while clarifying why it's version-specific;
- You can contribute to `update` and `feature` branches if you want. But I suggest talking to me about the contribution first, as those features may be under heavy editing or design work, thus risking obsoleting a contribution PR quickly;

Here are some notes on specific cases:
- If you're contributing a fix for an **already reported bug**, please explain why you chose it and how it affects you;
- If you're contributing a fix for an **unreported bug**, please provide reproduction steps for the bug, or open an issue for it first;
- If your PR is **sizable**, or greatly changes something in the mod, I ask you to contact me first so I can have an idea of what's being done. If you don't, the PR may be subject to rejection after a large amount of work has been done, and I'd rather not waste your time like that;
- If your PR is **porting the mod to a new Minecraft version**, please contact me first so I can establish a main branch for that version. If such branch already exists, feel free to open your PR.

### Breaking Changes

Farmer's Delight is a dependency for hundreds of add-ons and mods which integrate with it, so we have to be careful with how updates are handled. If your pull request contains breaking changes, such as method removals and API contract changes, **it will not be merged into a patch, but rather the next minor version**. This may take a while to go through, depending on the current update plans.

To ensure breakages are minimized, or if you'd like for the change to be added to a patch, adhere to the following:
- **Deprecate** methods instead of removing them. Mark them with `@Deprecated(forRemoval=true)`, so that add-on makers can be aware of them and act ahead of time;
- Avoid renaming JSON schemas for datapacks and resource pack features (I'm guilty of that myself);
- Make a build and run it on an instance with add-ons and other mods, to see if anything is causing a crash or bug unintentionally.

## Translations

Thank you for helping localize Farmer's Delight to other languages!

If you'd like to provide or update a translation, the preferred way to do so is through a pull request. If you're not savvy with Git or GitHub, you can also send me the lang directly for review. You will be credited for your help on the mod's changelog.

The following languages are updated by me directly, so contributions to them will be reviewed more strictly:
- en_us (English US);
- pt_br (Brazilian Portuguese);
- en_pt (Pirate Speak);

Some quick guidelines:
- I suggest working from the current **base branch**, as versions before it are no longer supported. Langs will be ported to newer versions later;
- Try not to reorder langs or remove the whitespaces between lang blocks, as they help categorize the different types of langs;
- You don't have to translate everything in one go! Feel free to make partial contributions if that's what you can do; any contribution is appreciated!;
- Please be aware that I don't speak most of these languages, and can only review it based on Google Translate. I can point out JSON syntax errors or potential inconsistencies, but if you want a language peer-review, I suggest asking another contributor for it;
	- I put my trust onto translators to not insert profanities or improper content on the mod's langs. If you are caught attempting to do so, **you will be banned from this repository**;
- Try not to add upcoming or unused langs to the version you're updating, and be mindful of which branch your translation is targeting.

## Thank you!

This project owes a lot to the community which keeps it alive and well, so thank you for contributing! ❤
