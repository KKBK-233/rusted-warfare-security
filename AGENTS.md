# 审计与修复工作

使用简体中文说明结果。新增注释使用中文，大型功能块用简短注释描述用途。提交信息采用 `X.y.z 简短描述`，描述控制在 20 字以内。

## 威胁模型

假设联机服务器、房主或其他玩家可能由攻击者控制，能够发送协议允许的数据以及畸形输入。分别追踪连接建立前、握手后、完成玩家登记后和对局开始后的可达行为。

保护目标包括本机文件与进程安全、房主对游戏状态的控制、对局可用性，以及房间目录数据和令牌的机密性与完整性。非预期加入是审计线索，事件是否由漏洞引起仍需要日志或可重复验证支持。

## 重点入口

- Steam 会话请求和大厅加入回调位于 `src/main/java/com/corrodinggames/rts/java/c/`。
- 直连、握手、登记和同步消息位于 `src/main/java/com/corrodinggames/rts/gameFramework/j/`。
- 地图、外部地块集和图层解析位于 `src/main/java/com/corrodinggames/rts/game/b/`。
- 存档与回放位于 `src/main/java/com/corrodinggames/rts/gameFramework/`。
- Mod、Workshop 资源与文件访问涉及 `gameFramework/i/`、`gameFramework/e/` 和 `gameFramework/utility/`。
- 桌面参数和调试功能涉及 `src/main/java/com/corrodinggames/rts/java/Main.java` 与 `src/main/java/com/corrodinggames/rts/a/`。

检查角色和消息方向、登记状态、长度和解压预算、XML 解析配置、资源路径边界及线程间状态一致性。认定漏洞时写明入口、攻击者需要的权限、关键校验和实际影响，并标明静态推断或运行验证。

## 反编译结果的使用

此基线经过文件覆盖检查，完整构建和运行验证仍待完成。涉及控制流的结论应尽可能对照合法取得的原始 JAR 字节码。只有依赖版本匹配时，仍需继续确认攻击输入是否能到达受影响的代码。

验证以自有本地测试环境为目标。修复应兼顾现有游戏协议与旧存档，记录失败输入的处理结果，并在条件允许时复测正常玩家加入、重连、状态同步及自定义地图加载。

发布 PR 或合并需取得维护者授权，常规本地提交和已授权的分支推送直接执行。
