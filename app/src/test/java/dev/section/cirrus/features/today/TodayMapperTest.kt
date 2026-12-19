package dev.section.cirrus.features.today

import dev.section.cirrus.data.remote.dto.ForecastDto
import dev.section.cirrus.di.NetworkModule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodayMapperTest {
    private val forecast: ForecastDto =
        NetworkModule.provideJson().decodeFromString(ForecastDto.serializer(), SAMPLE)

    @Test
    fun parsesIrregularKeys() {
        assertEquals(7.7, forecast.current.feelsLikeC, 0.0)
        assertEquals(3.1, forecast.current.airQuality!!.pm25, 0.0)
        assertEquals(1, forecast.current.airQuality!!.usEpaIndex)
        assertEquals(9.4, forecast.forecast.forecastDay[0].day.avgWetBulbC, 0.0)
        assertEquals(3, forecast.forecast.forecastDay.size)
    }

    @Test
    fun heroUsesCurrentConditionsAndTodaysRange() {
        val hero = forecast.toTodayContent().hero
        assertEquals("11°", hero.temp)
        assertEquals("Light rain shower", hero.condition)
        assertEquals("8° · 12° / 9°", hero.feels)
        assertEquals(1240, hero.code)
        assertTrue(hero.isDay)
    }

    @Test
    fun hoursStartAtTheCurrentHour() {
        val hours = forecast.toTodayContent().hours
        assertEquals("2 PM", hours.first().time)
        assertTrue(hours.first().isCurrent)
        assertFalse(hours[1].isCurrent)
        assertEquals(listOf("2 PM", "3 PM", "12 AM", "12 AM"), hours.map { it.time })
    }

    @Test
    fun midnightHoursCarryADayLabel() {
        val hours = forecast.toTodayContent().hours
        assertEquals(listOf(null, null, "Fri", "Sat"), hours.map { it.dayLabel })
    }

    @Test
    fun daysAreLabelledAndSummarised() {
        val days = forecast.toTodayContent().days
        assertEquals(listOf("Today", "Tomorrow"), days.take(2).map { it.label })
        assertEquals("Saturday", days[2].label)
        assertEquals("Gusts 46 km/h · UV 0 · Humidity 83%", days[0].details)
        assertEquals(71, days[0].rainChance)
    }

    @Test
    fun daylightIsDerivedFromSunTimes() {
        val daylight = forecast.toTodayContent().daylight!!
        assertEquals("7:55 AM", daylight.sunrise)
        assertEquals("3:51 PM", daylight.sunset)
        assertEquals("7h 56m", daylight.length)
        assertEquals(0.8025f, daylight.progress, 0.001f)
    }

    @Test
    fun moonIsMappedAlongsideTheSun() {
        val moon = forecast.toTodayContent().daylight!!.moon!!
        assertEquals("Waxing Crescent", moon.phase)
        assertEquals("9:53 AM", moon.moonrise)
        assertEquals("4:52 PM", moon.moonset)
    }

    @Test
    fun laterTimeAdvancesTheCurrentHourAndDaylight() {
        val content = forecast.toTodayContent(forecast.location.localtimeEpoch + 3600)
        assertEquals("3 PM", content.hours.first().time)
        assertEquals(0.9286f, content.daylight!!.progress, 0.001f)
    }

    @Test
    fun pastDaysAreDroppedAfterMidnight() {
        val content = forecast.toTodayContent(forecast.location.localtimeEpoch + 24 * 3600)
        assertEquals(listOf("Today", "Tomorrow"), content.days.map { it.label })
        assertEquals("12 AM", content.hours.first().time)
    }

    private companion object {
        val SAMPLE = """
{
  "location": {
    "name": "London",
    "region": "City of London, Greater London",
    "country": "United Kingdom",
    "lat": 51.5171,
    "lon": -0.1062,
    "tz_id": "Europe/London",
    "localtime_epoch": 1796912270,
    "localtime": "2026-12-10 14:17"
  },
  "current": {
    "last_updated_epoch": 1796912100,
    "last_updated": "2026-12-10 14:15",
    "temp_c": 11.1,
    "temp_f": 52.1,
    "is_day": 1,
    "condition": {
      "text": "Light rain shower",
      "icon": "//cdn.weatherapi.com/weather/64x64/day/353.png",
      "code": 1240
    },
    "wind_mph": 13.2,
    "wind_kph": 21.2,
    "wind_degree": 287,
    "wind_dir": "WNW",
    "pressure_mb": 1010,
    "pressure_in": 29.82,
    "precip_mm": 0.22,
    "precip_in": 0.01,
    "humidity": 77,
    "cloud": 75,
    "feelslike_c": 7.7,
    "feelslike_f": 45.9,
    "windchill_c": 8.7,
    "windchill_f": 47.7,
    "heatindex_c": 11.1,
    "heatindex_f": 52.1,
    "dewpoint_c": 7.3,
    "dewpoint_f": 45.1,
    "vis_km": 10,
    "vis_miles": 6,
    "uv": 0.3,
    "gust_mph": 28.7,
    "gust_kph": 46.2,
    "will_it_rain": 0,
    "chance_of_rain": 31,
    "will_it_snow": 0,
    "chance_of_snow": 0,
    "wetbulb_c": 9.1,
    "wetbulb_f": 48.4,
    "air_quality": {
      "co": 154,
      "no2": 11.1,
      "o3": 60,
      "so2": 0.8,
      "pm2_5": 3.1,
      "pm10": 6.6,
      "us-epa-index": 1,
      "gb-defra-index": 1
    }
  },
  "forecast": {
    "forecastday": [
      {
        "date": "2026-12-10",
        "date_epoch": 1796860800,
        "day": {
          "maxtemp_c": 11.8,
          "maxtemp_f": 53.3,
          "mintemp_c": 9.3,
          "mintemp_f": 48.8,
          "avgtemp_c": 10.8,
          "avgtemp_f": 51.4,
          "maxwind_mph": 13.4,
          "maxwind_kph": 21.6,
          "totalprecip_mm": 1.54,
          "totalprecip_in": 0.06,
          "totalsnow_cm": 0,
          "avgvis_km": 10,
          "avgvis_miles": 6,
          "avghumidity": 83,
          "daily_will_it_rain": 1,
          "daily_chance_of_rain": 71,
          "daily_will_it_snow": 0,
          "daily_chance_of_snow": 0,
          "condition": {
            "text": "Patchy rain nearby",
            "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
            "code": 1063
          },
          "uv": 0.4,
          "avgwetbulb_c": 9.4,
          "avgwetbulb_f": 48.9,
          "maxwetbulb_c": 11,
          "maxwetbulb_f": 51.7
        },
        "astro": {
          "sunrise": "07:55 AM",
          "sunset": "03:51 PM",
          "moonrise": "09:53 AM",
          "moonset": "04:52 PM",
          "moon_phase": "Waxing Crescent",
          "moon_illumination": 5,
          "is_moon_up": 1,
          "is_sun_up": 1
        },
        "hour": [
          {
            "time_epoch": 1796907600,
            "time": "2026-12-10 13:00",
            "temp_c": 11.3,
            "temp_f": 52.1,
            "is_day": 1,
            "condition": {
              "text": "Light rain shower",
              "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
              "code": 1240
            },
            "wind_mph": 13.2,
            "wind_kph": 21.2,
            "wind_degree": 287,
            "wind_dir": "WNW",
            "pressure_mb": 1010,
            "pressure_in": 29.82,
            "precip_mm": 0.22,
            "precip_in": 0.01,
            "snow_cm": 0,
            "humidity": 77,
            "cloud": 75,
            "feelslike_c": 7.7,
            "feelslike_f": 45.9,
            "windchill_c": 8.7,
            "windchill_f": 47.7,
            "heatindex_c": 11.1,
            "heatindex_f": 52.1,
            "dewpoint_c": 7.3,
            "dewpoint_f": 45.1,
            "will_it_rain": 0,
            "chance_of_rain": 29,
            "will_it_snow": 0,
            "chance_of_snow": 0,
            "vis_km": 10,
            "vis_miles": 6,
            "gust_mph": 28.7,
            "gust_kph": 45.9,
            "uv": 0.3,
            "wetbulb_c": 9.1,
            "wetbulb_f": 48.4
          },
          {
            "time_epoch": 1796911200,
            "time": "2026-12-10 14:00",
            "temp_c": 11.1,
            "temp_f": 52.1,
            "is_day": 1,
            "condition": {
              "text": "Light rain shower",
              "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
              "code": 1240
            },
            "wind_mph": 13.2,
            "wind_kph": 21.2,
            "wind_degree": 287,
            "wind_dir": "WNW",
            "pressure_mb": 1010,
            "pressure_in": 29.82,
            "precip_mm": 0.22,
            "precip_in": 0.01,
            "snow_cm": 0,
            "humidity": 77,
            "cloud": 75,
            "feelslike_c": 7.7,
            "feelslike_f": 45.9,
            "windchill_c": 8.7,
            "windchill_f": 47.7,
            "heatindex_c": 11.1,
            "heatindex_f": 52.1,
            "dewpoint_c": 7.3,
            "dewpoint_f": 45.1,
            "will_it_rain": 0,
            "chance_of_rain": 31,
            "will_it_snow": 0,
            "chance_of_snow": 0,
            "vis_km": 10,
            "vis_miles": 6,
            "gust_mph": 28.7,
            "gust_kph": 46.2,
            "uv": 0.3,
            "wetbulb_c": 9.1,
            "wetbulb_f": 48.4
          },
          {
            "time_epoch": 1796914800,
            "time": "2026-12-10 15:00",
            "temp_c": 10.8,
            "temp_f": 52.1,
            "is_day": 1,
            "condition": {
              "text": "Light rain shower",
              "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
              "code": 1240
            },
            "wind_mph": 13.2,
            "wind_kph": 21.2,
            "wind_degree": 287,
            "wind_dir": "WNW",
            "pressure_mb": 1010,
            "pressure_in": 29.82,
            "precip_mm": 0.22,
            "precip_in": 0.01,
            "snow_cm": 0,
            "humidity": 77,
            "cloud": 75,
            "feelslike_c": 7.7,
            "feelslike_f": 45.9,
            "windchill_c": 8.7,
            "windchill_f": 47.7,
            "heatindex_c": 11.1,
            "heatindex_f": 52.1,
            "dewpoint_c": 7.3,
            "dewpoint_f": 45.1,
            "will_it_rain": 0,
            "chance_of_rain": 30,
            "will_it_snow": 0,
            "chance_of_snow": 0,
            "vis_km": 10,
            "vis_miles": 6,
            "gust_mph": 28.7,
            "gust_kph": 45.7,
            "uv": 0.3,
            "wetbulb_c": 9.1,
            "wetbulb_f": 48.4
          }
        ]
      },
      {
        "date": "2026-12-11",
        "date_epoch": 1796947200,
        "day": {
          "maxtemp_c": 11.8,
          "maxtemp_f": 53.3,
          "mintemp_c": 9.3,
          "mintemp_f": 48.8,
          "avgtemp_c": 10.8,
          "avgtemp_f": 51.4,
          "maxwind_mph": 13.4,
          "maxwind_kph": 21.6,
          "totalprecip_mm": 1.54,
          "totalprecip_in": 0.06,
          "totalsnow_cm": 0,
          "avgvis_km": 10,
          "avgvis_miles": 6,
          "avghumidity": 83,
          "daily_will_it_rain": 1,
          "daily_chance_of_rain": 71,
          "daily_will_it_snow": 0,
          "daily_chance_of_snow": 0,
          "condition": {
            "text": "Patchy rain nearby",
            "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
            "code": 1063
          },
          "uv": 0.4,
          "avgwetbulb_c": 9.4,
          "avgwetbulb_f": 48.9,
          "maxwetbulb_c": 11,
          "maxwetbulb_f": 51.7
        },
        "astro": {
          "sunrise": "07:55 AM",
          "sunset": "03:51 PM",
          "moonrise": "09:53 AM",
          "moonset": "04:52 PM",
          "moon_phase": "Waxing Crescent",
          "moon_illumination": 5,
          "is_moon_up": 1,
          "is_sun_up": 1
        },
        "hour": [
          {
            "time_epoch": 1796947200,
            "time": "2026-12-11 00:00",
            "temp_c": 8.8,
            "temp_f": 52.1,
            "is_day": 1,
            "condition": {
              "text": "Light rain shower",
              "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
              "code": 1240
            },
            "wind_mph": 13.2,
            "wind_kph": 21.2,
            "wind_degree": 287,
            "wind_dir": "WNW",
            "pressure_mb": 1010,
            "pressure_in": 29.82,
            "precip_mm": 0.22,
            "precip_in": 0.01,
            "snow_cm": 0,
            "humidity": 77,
            "cloud": 75,
            "feelslike_c": 7.7,
            "feelslike_f": 45.9,
            "windchill_c": 8.7,
            "windchill_f": 47.7,
            "heatindex_c": 11.1,
            "heatindex_f": 52.1,
            "dewpoint_c": 7.3,
            "dewpoint_f": 45.1,
            "will_it_rain": 0,
            "chance_of_rain": 47,
            "will_it_snow": 0,
            "chance_of_snow": 0,
            "vis_km": 10,
            "vis_miles": 6,
            "gust_mph": 28.7,
            "gust_kph": 28.6,
            "uv": 0.3,
            "wetbulb_c": 9.1,
            "wetbulb_f": 48.4
          }
        ]
      },
      {
        "date": "2026-12-12",
        "date_epoch": 1797033600,
        "day": {
          "maxtemp_c": 11.8,
          "maxtemp_f": 53.3,
          "mintemp_c": 9.3,
          "mintemp_f": 48.8,
          "avgtemp_c": 10.8,
          "avgtemp_f": 51.4,
          "maxwind_mph": 13.4,
          "maxwind_kph": 21.6,
          "totalprecip_mm": 1.54,
          "totalprecip_in": 0.06,
          "totalsnow_cm": 0,
          "avgvis_km": 10,
          "avgvis_miles": 6,
          "avghumidity": 83,
          "daily_will_it_rain": 1,
          "daily_chance_of_rain": 71,
          "daily_will_it_snow": 0,
          "daily_chance_of_snow": 0,
          "condition": {
            "text": "Patchy rain nearby",
            "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
            "code": 1063
          },
          "uv": 0.4,
          "avgwetbulb_c": 9.4,
          "avgwetbulb_f": 48.9,
          "maxwetbulb_c": 11,
          "maxwetbulb_f": 51.7
        },
        "astro": {
          "sunrise": "07:55 AM",
          "sunset": "03:51 PM",
          "moonrise": "09:53 AM",
          "moonset": "04:52 PM",
          "moon_phase": "Waxing Crescent",
          "moon_illumination": 5,
          "is_moon_up": 1,
          "is_sun_up": 1
        },
        "hour": [
          {
            "time_epoch": 1797033600,
            "time": "2026-12-12 00:00",
            "temp_c": 1.7,
            "temp_f": 52.1,
            "is_day": 1,
            "condition": {
              "text": "Partly Cloudy",
              "icon": "//cdn.weatherapi.com/weather/64x64/day/176.png",
              "code": 1003
            },
            "wind_mph": 13.2,
            "wind_kph": 21.2,
            "wind_degree": 287,
            "wind_dir": "WNW",
            "pressure_mb": 1010,
            "pressure_in": 29.82,
            "precip_mm": 0.22,
            "precip_in": 0.01,
            "snow_cm": 0,
            "humidity": 77,
            "cloud": 75,
            "feelslike_c": 7.7,
            "feelslike_f": 45.9,
            "windchill_c": 8.7,
            "windchill_f": 47.7,
            "heatindex_c": 11.1,
            "heatindex_f": 52.1,
            "dewpoint_c": 7.3,
            "dewpoint_f": 45.1,
            "will_it_rain": 0,
            "chance_of_rain": 13,
            "will_it_snow": 0,
            "chance_of_snow": 0,
            "vis_km": 10,
            "vis_miles": 6,
            "gust_mph": 28.7,
            "gust_kph": 6.0,
            "uv": 0.3,
            "wetbulb_c": 9.1,
            "wetbulb_f": 48.4
          }
        ]
      }
    ]
  },
  "alerts": {
    "alert": []
  }
}
"""
    }
}
