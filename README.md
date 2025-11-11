# Quiz App
quiz app fetches from github raw url contains streak, auto nav and scoring system

# code breakdown
- It uses hilt for DI and creates modules for `gson` and `retrofit` for networking `chucker` for debugging network calls
- **`Provider Layer`** - is used in cases when we have multiple providers like mock or api or multiple api providers
- **`Repo Layer`** - used for fetching the required data from multiple sources either local DB or api and transforms it to a custom result handler that gives clear distinction and propogates success and error
- **`Model Layer`** - this layer is used in ui layer separating the domain and ui this layer provides the models for the ui thus ui doesnt get affected by any domain or api changes
- **`Actions`** - actions are anything user triggred actions thats passed to vm and vm handles the rest
- **`Effects`** - effects are basically ui triggers that are done either based on user actions or any vm state changes can also be used to provide users messages using toast or snackbar

# what does app do
app iterates over the list of questions fetched from the api, tracks the streak and auto navigates and streak breaks if given wrong answer

# what can be improved
- better landscape
- large screen support,
- better happtic feedback,
- some kind of illustration or lottie animation on result screen 
- handle error screen
- better loading screen