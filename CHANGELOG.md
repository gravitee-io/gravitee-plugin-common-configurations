## [1.5.2](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.5.1...1.5.2) (2026-12-18)


### Bug Fixes

* **ssl:** accept an empty type for a "None" trust store or key store ([9b744f1](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/9b744f19c88a7e2ea30d9dab530eba518ec2e559))

## [1.5.1](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.5.0...1.5.1) (2026-07-17)


### Bug Fixes

* resolve explicit null maxWaitQueueSize to unbounded (-1) like absent ([#31](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/31)) ([0dace2b](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/0dace2bf5a756e57f69fea86f98c64a26f04a1b1))

# [1.5.0](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.4.0...1.5.0) (2026-07-17)


### Features

* add configurable connection pool max wait queue size and max connection lifetime ([#27](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/27)) ([f444bb2](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/f444bb228e51b119d1bf3ac528f20d9b2d2270c2))

# [1.4.0](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.3.0...1.4.0) (2026-06-03)


### Features

* **redis:** add Redis Cluster options and mapper support [APIM-14146] ([#23](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/23)) ([9efea0c](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/9efea0c985deda8df514ccca1f5961a0d6933925))

# [1.3.0](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.2.3...1.3.0) (2026-05-07)


### Features

* **ssl:** expose hostnameVerificationAlgorithm and multi-cert PEM ([#20](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/20)) ([67ff890](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/67ff890540e265a42b99587988d6aa4ce322d00f))

## [1.2.3](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.2.2...1.2.3) (2026-05-04)


### Bug Fixes

* **ssl:** align None trustStore/keyStore const with Java enum value ([450a347](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/450a347265d3fcffcdb00bc7807db61b39f3c417))

## [1.2.2](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.2.1...1.2.2) (2026-04-23)


### Bug Fixes

* **ssl:** expose tlsProtocols, tlsCiphers, alpn, openSsl on SslOptions ([#19](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/19)) ([9036918](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/90369183686bec2d7e0d13c463e0f8f93427ae06))

## [1.2.1](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.2.0...1.2.1) (2026-04-21)


### Bug Fixes

* **redis:** default sentinel enabled to true to preserve backcompat ([#15](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/15)) ([f203cf2](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/f203cf2ac2552a17646430eb7fe3f480124c6bb0))

# [1.2.0](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.1.0...1.2.0) (2026-04-21)


### Features

* **redis:** add RedisClientOptions and mapper for Vert.x 5 ([#14](https://github.com/gravitee-io/gravitee-plugin-common-configurations/issues/14)) ([c173252](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/c1732523668fbccf4528777155f9543f51395611))

# [1.1.0](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.0.0...1.1.0) (2026-01-21)


### Features

* refine some default http2 settings ([d9cb7a0](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/d9cb7a029970bdd5d0c099b223a9edf7fcb4eb7a))

# 1.0.0 (2025-12-11)


### Bug Fixes

* fix pom for javadoc generation ([ae387ce](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/ae387ce2dbcc16f3490bb59ed35307c20fee3938))
* standardize EL support label ([418c6c1](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/418c6c1221fb017f00dea50361ec3fa1a2a90597))


### Features

* add tcp configuration ([76c16ff](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/76c16ff92da74bab33cd09fc44e7cd2b1d19fcab))
* share http proxy and client options, and ssl options ([136d9bf](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/136d9bf2c408a28f8d001ca64dd0a5f3a10332ac))

# [1.0.0-alpha.4](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.0.0-alpha.3...1.0.0-alpha.4) (2025-12-05)


### Features

* add tcp configuration ([abcb968](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/abcb968a1310d95760df21be91c93f89848be516))

# [1.0.0-alpha.3](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.0.0-alpha.2...1.0.0-alpha.3) (2025-12-04)


### Bug Fixes

* standardize EL support label ([733c576](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/733c576aba2801a7b55bd6f29eb3a13f7277a321))

# [1.0.0-alpha.2](https://github.com/gravitee-io/gravitee-plugin-common-configurations/compare/1.0.0-alpha.1...1.0.0-alpha.2) (2025-12-01)


### Bug Fixes

* fix pom for javadoc generation ([7687850](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/76878508e27f49947f349ae691b8968c8ba83ed9))

# 1.0.0-alpha.1 (2025-12-01)


### Features

* share http proxy and client options, and ssl options ([29d042d](https://github.com/gravitee-io/gravitee-plugin-common-configurations/commit/29d042d170f6905bf9801921e0fe1770ecde75e3))
