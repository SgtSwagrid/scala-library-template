<div align="center">
  <h1>📚 Scala Library Template</h1>
  <p>A reusable template for Scala libraries deployed to <a href="https://central.sonatype.com/">Maven Central</a>.</p>
</div>

<br><br>

> "Perfection is achieved not when there is nothing more to add, but when there is nothing left to take away." — Antoine de Saint-Exupéry.

<br>

## 📋 What's included?

1. Everything from [Scala Library Config](https://github.com/SgtSwagrid/scala-library-config), including reasonable [Scalafmt](https://scalameta.org/scalafmt/) settings, CI pipelines for build integrity, and some IDE config.
2. Automatic deployment to Maven Central using [sbt-ci-release](https://github.com/sbt/sbt-ci-release).
3. Example build configuration and setup instructions.

## 🔨 How to use this template

### 1. Create your repository

Click '[**Use this template**](https://github.com/new?template_name=scala-library-template&template_owner=SgtSwagrid)' on GitHub, and follow the instructions to create a new repository for your library.
All files herein will be copied as-is.

### 2. Configure [build.sbt](build.sbt) and [release.sbt](release.sbt)

Replace every placeholder with real values for your project.
The sbt settings necessary for publishing are defined by `sbt-ci-release` and are documented [here](https://github.com/sbt/sbt-ci-release?tab=readme-ov-file#sbt).

#### Settings to update in `release.sbt`:

| Name | Purpose | Example |
| ---- | ------- | ------- |
| `description` | A one-sentence summary of your library, published to Maven Central. | `Finds food for hungry dogs.` |
| `homepage` | Your library's website, such as its Scaladoc site from [step 6](#6-publish-the-scaladoc-documentation-with-github-pages). | `nohungrydogs.org/dog-food-finder` |
| `organization` | Your organisation's package namespace. | `org.nohungrydogs` |
| `organizationName` | Your organisation's name. | `No Hungry Dogs` |
| `organizationHomepage` | Your organisation's website. | `nohungrydogs.org` |
| [`versionScheme`](https://www.scala-sbt.org/1.x/docs/Publishing.html#Version+scheme) | What does the version number say about binary compatibility? | `strict` |
| `licenses` | The license under which your library is released. Update [`LICENSE.md`](LICENSE.md) to match. | [`MIT`](https://opensource.org/license/mit) |
| `developers` | The individual developers who contribute to your library. | `SgtSwagrid` |

#### Settings to update in `build.sbt`:

| Name | Purpose | Example |
| ---- | ------- | ------- |
| `packagePrefix` | IntelliJ's implicit package prefix for all code files. | `org.nohungrydogs` |
| Name of subproject (following `lazy val`) | Your library's name, or the name of a particular module. | `dog-food-finder` |
| Scaladoc title (`-project` in `ScalaUnidoc / unidoc / scalacOptions`) | The title of your library's Scaladoc site. | `Dog Food Finder` |

#### Multiple modules

Each subproject listed in `build.sbt` is published as a separate artefact on Maven (albeit under the same versioning),
which is useful if you want a modular design whereby downstream users need not include all facets of your library.
Typically in this case you'll introduce one top-level subdirectory for each subproject.

#### A note on sbt settings

Settings are read from every `.sbt` file in the project root.
It doesn't matter what they are called, other than that sbt simply concatenates their contents in alphabetical order of their names.
A division between build information and publishing information is introduced for convenience.

### 3. Set up your Maven Central account

1. Create an account on [Maven Central](https://central.sonatype.com) to enable publishing, if you don't already have one.
2. [Register](https://central.sonatype.com/publishing/namespaces) your namespace (e.g. `org.nohungrydogs`).
   This should match the `organization` setting in `release.sbt`.
3. [Generate](https://central.sonatype.com/usertoken) a user token.
   This will give you a username and password, which you can add as repository secrets (see [step 5](#5-add-repository-secrets)).

### 4. Generate a PGP key for signing releases

Execute the following on your local machine to generate a [PGP](https://en.wikipedia.org/wiki/Pretty_Good_Privacy) key:

```bash
# Generate a new PGP key, making sure to remember your passphrase:
gpg --gen-key

# Expose the secret key in base64, using the public key provided by the above:
gpg --armor --export-secret-keys <PUBLIC_KEY> | base64

# Upload the public key to a keyserver:
gpg --keyserver keyserver.ubuntu.com --send-keys <PUBLIC_KEY>
```

### 5. Add repository secrets

Add the following secrets to your repository on GitHub, to allow publishing as part of an automated workflow:

| Secret                    | Value                                                                                                                                                               |
|---------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `SONATYPE_USERNAME`       | Username from Maven user token in [step 3](#3-set-up-your-maven-central-account).                                                                                   |
| `SONATYPE_PASSWORD`       | Password from Maven user token in [step 3](#3-set-up-your-maven-central-account).                                                                                   |
| `PGP_SECRET`              | Base64-encoded PGP private key from [step 4](#4-generate-a-pgp-key-for-signing-releases).                                                                           |
| `PGP_PASSPHRASE`          | Passphrase used when generating the PGP key in [step 4](#4-generate-a-pgp-key-for-signing-releases).                                                                |
| `GH_TOKEN`                | A GitHub [PAT](https://github.com/settings/personal-access-tokens) with read and write access to the contents, pull requests and administration of your repository. |
| `CLAUDE_CODE_OAUTH_TOKEN` | OAuth token from `claude setup-token`, for [Claude Code](https://claude.com/product/claude-code) agentic workflows (optional).                                      |

Secrets can be added from the GitHub web interface by navigating as follows from your repository's page:

> **Settings → Secrets and variables → Actions**

### 6. Publish the Scaladoc documentation with GitHub Pages

This project is configured to automatically extract and publish all [Scaladoc](https://docs.scala-lang.org/style/scaladoc.html) content
as a stand-alone website using [GitHub Pages](https://pages.github.com/).

All you need to do is configure GitHub to deploy the site from the branch named `docs`,
which will be automatically created following the first release.
You can find this setting under:

> **Settings → Pages**

## 👮‍♂️ License

The included MIT license should be considered only as part of the template, and is not binding.
This repository is hereby released to the public domain, to be used freely.
In particular, and contra [LICENSE.md](LICENSE.md), you may remove the license text from copies.

## 🤝 Contributing

[CONTRIBUTING.md](CONTRIBUTING.md) is also part of the template, and does not _necessarily_ apply to contributions to the template itself.
The most important thing to know is that many of the configuration files are automatically synced from [Scala Library Config](https://github.com/SgtSwagrid/scala-library-config), and should be updated there rather than here.

## 👁️ See also

- Check out [Scala Website Template](https://github.com/SgtSwagrid/scala-website-template) for a similar template to quickly start a new full stack website in Scala.
- This project is configured by [Scala Library Config](https://github.com/SgtSwagrid/scala-library-config).

<br/><br/><br/><br/>
<h3 align="center">⬆️ Delete • Keep ⬇️</h3>
<br/><br/><br/><br/>

<div align="center">

  <h1>✨ My Library</h1>
  <p>A very cool Scala library that does something great.</p>
  
  <!-- Update the following URLS to show live build status in your README. -->
  <span>
    <a href="https://github.com/SgtSwagrid/scala-library-template/actions/workflows/build-integrity.yml"><img src="https://github.com/SgtSwagrid/scala-library-template/actions/workflows/build-integrity.yml/badge.svg" alt="Build status" /></a>
    <a href="https://central.sonatype.com/artifact/com.alecdorrington/scala-library-template_3"><img src="https://img.shields.io/maven-central/v/com.alecdorrington/scala-library-template_3.svg" alt="Maven Central" /></a>
    <a href="https://alecdorrington.com/scala-library-template"><img src="https://img.shields.io/badge/docs-latest-blue.svg" alt="Documentation" /></a>
  </span>
  
</div>

> [!WARNING]
> My Library is still a prototype. Anything could be broken or change between minor versions.

## ⬇️ Installation

The following applies for [Scala 3](https://www.scala-lang.org/) projects built with [sbt 2](https://www.scala-sbt.org/).
Add the library to your `build.sbt` file, with the desired version number (e.g. [latest](../../releases/latest)):

<!-- Replace with the details for your own library. -->
```scala
libraryDependencies += "com.alecdorrington" %% "scala-library-template" % "{version}"
```

## 👁️ See also

- This library was made using [Scala Library Template](https://github.com/SgtSwagrid/scala-library-template).
