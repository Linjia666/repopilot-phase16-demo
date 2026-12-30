# repopilot-phase16-demo

RepoPilot Phase 16 实机演示用的独立公开测试仓库。

`DiscountCalculator` 存在一个边界缺陷：恰好满 100 元（10000 分）时未按规则打 9 折，
对应测试 `exactlyOneHundredYuanGetsTenPercentOff` 当前失败。修复补丁经 RepoPilot
沙箱验证、G2 批准、G3 交付后，由 G4 在此仓库创建 PR，PR 触发的 CI 应变绿。
