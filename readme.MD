# Mitä Retrofit tekee

- Retrofit hallitsee HTTP-pyyntöjä.

# Miten JSON muutetaan dataluokiksi

- Retrofit käyttää Gson-kirjastoa, joka lukee JSON-vastauksen ja muuntaa sen automaattisesti dataluokiksi.

# Miten coroutines toimii tässä

- API-kutsu tehdään viewModelista. Kun vastaus saapuu, viewModel päivittää UI-tilan. Compose reagoi tilan muutokseen ja päivittää näkymän automaattisesti.


# Miten UI-tila toimii

- UI-tila sisältää isLoading, weather ja erro. Kun tila muuttuu, compose suorittaa uudelleenpiirron automaattisesti.


# Miten API-key on tallennettu

- API-avain tallennettu local.properties
- build.gradle lukee avaimen ja lisää sen BuildConfig-luokkaan
- ViewModel käyttää BuildConfig.OPEN_WEATHER_API_KEY
- Retrofit lähettää avaimen appid-parametrina API-kutsussa

