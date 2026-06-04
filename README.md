# AndroidModularTemplate

现代 Android 模块化工程模板，面向中大型原生 Android 应用。

## 技术栈

- Kotlin 2.3.21
- Android Gradle Plugin 9.1.0
- Gradle 9.3.1
- JDK 17
- Jetpack Compose BOM 2026.04.01
- Hilt 2.59.2 + KSP
- Navigation3
- Retrofit + OkHttp
- Room 2.8.4 + DataStore + Paging3

说明：截至 2026-06-04，Kotlin 2.4.0 已发布，但 Hilt/Dagger 2.59.2 的注解处理还不能读取 Kotlin 2.4.0 metadata。模板为了保证可直接运行，采用 Kotlin 2.3.21 作为当前兼容基线。

如果 Android Studio 提示不支持 AGP 9.2.0，保持当前模板的 AGP 9.1.0 + Gradle 9.3.1 即可，不需要升级 Android Studio。

## 运行

```bash
export ANDROID_HOME=/Users/sean/Library/Android/sdk
export ANDROID_SDK_ROOT=/Users/sean/Library/Android/sdk
./gradlew :app:assembleDebug
```

如果你的 SDK 不在默认位置，复制 `local.properties.example` 为 `local.properties` 并修改 `sdk.dir`。

## 模块

- `:app`：应用入口和 Navigation3 根容器。
- `:domain`：UseCase 和 Repository 接口。
- `:core:model`：领域模型。
- `:core:common`：通用结果、错误、Dispatcher。
- `:core:network`：API、DTO、Retrofit、OkHttp。
- `:core:database`：Room 数据库、DAO、Entity。
- `:core:datastore`：用户偏好。
- `:core:data`：Repository 实现、Mapper、RemoteMediator。
- `:core:ui`：通用 Compose 状态组件。
- `:feature:home`：首页列表和分页示例。
- `:feature:settings`：设置页和 DataStore 示例。

## 验证

```bash
./gradlew :app:assembleDebug
./gradlew testDebugUnitTest
./gradlew lintDebug
```
