package com.example.aeris.data.mapper

import com.example.aeris.data.local.entities.ConditionEntity
import com.example.aeris.data.local.entities.CurrentEntity
import com.example.aeris.data.local.entities.LocationEntity
import com.example.aeris.data.local.entities.WeatherResponseEntity
import com.example.aeris.data.remote.dataModels.Condition
import com.example.aeris.data.remote.dataModels.Current
import com.example.aeris.data.remote.dataModels.Location
import com.example.aeris.data.remote.dataModels.WeatherResponse

fun WeatherResponse.toEntity(): WeatherResponseEntity {
    return WeatherResponseEntity(
        current = this.current.toEntity(),
        location = this.location.toEntity()
    )
}

fun Location.toEntity(): LocationEntity {
    return LocationEntity(
        country = this.country,
        lat = this.lat,
        localtime = this.localtime,
        localtime_epoch = this.localtime_epoch,
        lon = this.lon,
        name = this.name,
        region = this.region,
        tz_id = this.tz_id
    )
}

fun Current.toEntity(): CurrentEntity {
    return CurrentEntity(
        cloud = this.cloud,
        condition = this.condition.toEntity(),
        feelslike_c = this.feelslike_c,
        humidity = this.humidity,
        is_day = this.is_day,
        last_updated = this.last_updated,
        last_updated_epoch = this.last_updated_epoch,
        precip_in = this.precip_in,
        precip_mm = this.precip_mm,
        pressure_in = this.pressure_in,
        pressure_mb = this.pressure_mb,
        temp_c = this.temp_c,
        temp_f = this.temp_f,
        uv = this.uv,
        vis_km = this.vis_km,
        vis_miles = this.vis_miles,
        wind_degree = this.wind_degree,
        wind_dir = this.wind_dir,
        wind_kph = this.wind_kph,
        wind_mph = this.wind_mph,

        )
}
fun Condition.toEntity(): ConditionEntity {
    return ConditionEntity(
        code = this.code,
        icon = this.icon,
        text = this.text
    )
}
