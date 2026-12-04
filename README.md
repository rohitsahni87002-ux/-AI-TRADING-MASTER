# AI TRADING MASTER

An Android-first personal market-analysis application. It does not place broker orders.

## Included in this foundation
- Jetpack Compose dashboard
- India market selector: NIFTY 50, BANK NIFTY, SENSEX
- Explicit demo/no-live-data state
- Sample illustrative chart
- Technical indicator calculations: SMA, EMA, RSI, MACD
- Basic swing structure classification
- Heuristic FVG and order-block prototypes
- Position sizing and risk/reward calculations
- Black-Scholes European option Greeks
- Minimal long-only backtest example
- GitHub Actions debug APK build

## Important limitations
This is a starter foundation, not a production trading system. No NSE/BSE live feed is connected. No quote is fabricated. Chart points are illustrative only. SMC/order-block logic is heuristic and requires extensive validation. The backtest omits fees, slippage, taxes, corporate actions and realistic execution modelling. Option Greeks depend on user-supplied assumptions and are not exchange quotes.

Before adding live data, select a provider whose contract explicitly permits the intended use and follow its authentication, redistribution and display rules. Never commit API keys to GitHub.

## Build
The GitHub Actions workflow builds `:app:assembleDebug` with JDK 17 and Gradle 8.9. Download the APK from the successful workflow run's Artifacts section.

## Package
`com.aitradingmaster.app`
