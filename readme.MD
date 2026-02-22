# Mitä Room tekee

- Room tallentaa viimeisimmän haetun sään paikallisesti puhelimeen.
- Jos data on alle 30min vanhaa, sovellus käyttää Roomissa olevaa dataa.
- Jos data on yli 30min vanhaa, sovellus hakee uuden datan API:sta ja tallentaa sen Roomiin.

# projektin rakenne
data/
 ├── model/
 │    ├── WeatherResponse.kt
 │    └── WeatherEntity.kt
 │
 ├── remote/
 │    ├── WeatherApiService.kt
 │    └── RetrofitInstance.kt
 │
 ├── local/
 │    ├── WeatherDao.kt
 │    └── AppDatabase.kt
 │
 └── repository/
      └── WeatherRepository.kt

viewmodel/
 └── WeatherViewModel.kt

view/
 └── WeatherScreen.kt


# miten datavirta kulkee

1. Käyttäjä painaa "Hae sää"
2. UI kutsuu viewModel.fetchWeather(city)
3. ViewModel kutsuu repository.getWeather(city)
4. Repository
- tarkistaa Roomin
- tarvittaessa kutsuu Retrofit APIa
5. Repository palauttaa WeatherEntity-olion
6. ViewModel päivittää WeatherUiState-tilan
7. Compose UI reagoi tilamuutokseen automaattisesti

# miten välimuistilogiikka toimii

- Kun säätä haetaan, ensin tarkistetaan löytyykö data Roomista
- Jos dataa löytyy ja se on alle 30min vanhaa, käytetään Room-dataa
- Jos data puuttuu tai on yli 30min vanhaa, haetaan API:sta
- API-haun jälkeen uusi data tallennetaan Roomiin aikaleiman kanssa

# video

- https://youtu.be/dyjC9a4sUVA 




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

