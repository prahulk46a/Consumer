package com.example.consumer.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "sensor_data")
//@Getter
//@Setter
@NoArgsConstructor

public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sensorId;
    private Instant timestamp;

    // ---- Environmental ----
    private double temperature;
    private double humidity;
    private double pressure;
    private double altitude;
    private double dewPoint;
    private double windSpeed;
    private double windDirection;
    private double uvIndex;
    private double rainfall;
    private double snowfall;
    private double soilMoisture;
    private double soilPH;
    private double soilNutrients;
    private double airQualityIndex;
    private double co2Level;
    private double o2Level;
    private double methaneLevel;
    private double pm25;
    private double pm10;
    private double noiseLevel;

    // ---- Electrical ----
    private double voltage1;
    private double voltage2;
    private double voltage3;
    private double voltage4;
    private double voltage5;
    private double voltage6;
    private double voltage7;
    private double voltage8;
    private double voltage9;
    private double voltage10;

    private double current1;
    private double current2;
    private double current3;
    private double current4;
    private double current5;
    private double current6;
    private double current7;
    private double current8;
    private double current9;
    private double current10;

    private double power1;
    private double power2;
    private double power3;
    private double power4;
    private double power5;

    private double energy1;
    private double energy2;
    private double energy3;
    private double energy4;
    private double energy5;

    // ---- GPS ----
    private double latitude;
    private double longitude;
    private double altitudeGps;
    private double speed;
    private double direction;
    private double satelliteCount;
    private double hdop;
    private double vdop;
    private double pdop;
    private double gpsAccuracy;
    private double gpsTimestamp;
    private double fixStatus;
    private double groundSpeed;
    private double climbRate;
    private double heading;

    // ---- Motion ----
    private double accelerationX;
    private double accelerationY;
    private double accelerationZ;
    private double gyroX;
    private double gyroY;
    private double gyroZ;
    private double magnetometerX;
    private double magnetometerY;
    private double magnetometerZ;
    private double stepCount;
    private double strideLength;
    private double motionType;
    private double orientation;
    private double vibrationLevel;
    private double angularVelocity;

    // ---- Health ----
    private double heartRate;
    private double spo2;
    private double ecg;
    private double respirationRate;
    private double bodyTemp;
    private double bloodPressureSystolic;
    private double bloodPressureDiastolic;
    private double glucoseLevel;
    private double stressIndex;
    private double fatigueLevel;
    private double hydrationLevel;
    private double skinConductance;
    private double sleepStage;
    private double muscleActivity;
    private double brainWaves;

    // ---- System ----
    private double deviceId;
    private double firmwareVersion;
    private double hardwareVersion;
    private double batteryLevel;
    private double chargingStatus;
    private double signalStrength;
    private double connectionType;
    private double uptime;
    private double memoryUsage;
    private double cpuUsage;
    private double diskUsage;
    private double temperatureInternal;
    private double errorCode;
    private double warningCode;
    private double resetCount;
    private double watchdogStatus;
    private double logLevel;
    private double configVersion;
    private double deviceMode;
    private double sessionId;

    // ---- Generic placeholders to reach 200 ----
    private double param116;
    private double param117;
    private double param118;
    private double param119;
    private double param120;

    private double param121;
    private double param122;
    private double param123;
    private double param124;
    private double param125;

    private double param126;
    private double param127;
    private double param128;
    private double param129;
    private double param130;

    private double param131;
    private double param132;
    private double param133;
    private double param134;
    private double param135;

    private double param136;
    private double param137;
    private double param138;
    private double param139;
    private double param140;

    private double param141;
    private double param142;
    private double param143;
    private double param144;
    private double param145;

    private double param146;
    private double param147;
    private double param148;
    private double param149;
    private double param150;

    private double param151;
    private double param152;
    private double param153;
    private double param154;
    private double param155;

    private double param156;
    private double param157;
    private double param158;
    private double param159;
    private double param160;

    private double param161;
    private double param162;
    private double param163;
    private double param164;
    private double param165;

    private double param166;
    private double param167;
    private double param168;
    private double param169;
    private double param170;

    private double param171;
    private double param172;
    private double param173;
    private double param174;
    private double param175;

    private double param176;
    private double param177;
    private double param178;
    private double param179;
    private double param180;

    private double param181;
    private double param182;
    private double param183;
    private double param184;
    private double param185;

    private double param186;
    private double param187;
    private double param188;
    private double param189;
    private double param190;

    private double param191;
    private double param192;
    private double param193;
    private double param194;
    private double param195;

    private double param196;
    private double param197;
    private double param198;
    private double param199;
    private double param200;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSensorId() {
        return sensorId;
    }

    public void setSensorId(String sensorId) {
        this.sensorId = sensorId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }

    public double getAltitude() {
        return altitude;
    }

    public void setAltitude(double altitude) {
        this.altitude = altitude;
    }

    public double getDewPoint() {
        return dewPoint;
    }

    public void setDewPoint(double dewPoint) {
        this.dewPoint = dewPoint;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public double getWindDirection() {
        return windDirection;
    }

    public void setWindDirection(double windDirection) {
        this.windDirection = windDirection;
    }

    public double getUvIndex() {
        return uvIndex;
    }

    public void setUvIndex(double uvIndex) {
        this.uvIndex = uvIndex;
    }

    public double getRainfall() {
        return rainfall;
    }

    public void setRainfall(double rainfall) {
        this.rainfall = rainfall;
    }

    public double getSnowfall() {
        return snowfall;
    }

    public void setSnowfall(double snowfall) {
        this.snowfall = snowfall;
    }

    public double getSoilMoisture() {
        return soilMoisture;
    }

    public void setSoilMoisture(double soilMoisture) {
        this.soilMoisture = soilMoisture;
    }

    public double getSoilPH() {
        return soilPH;
    }

    public void setSoilPH(double soilPH) {
        this.soilPH = soilPH;
    }

    public double getSoilNutrients() {
        return soilNutrients;
    }

    public void setSoilNutrients(double soilNutrients) {
        this.soilNutrients = soilNutrients;
    }

    public double getAirQualityIndex() {
        return airQualityIndex;
    }

    public void setAirQualityIndex(double airQualityIndex) {
        this.airQualityIndex = airQualityIndex;
    }

    public double getCo2Level() {
        return co2Level;
    }

    public void setCo2Level(double co2Level) {
        this.co2Level = co2Level;
    }

    public double getO2Level() {
        return o2Level;
    }

    public void setO2Level(double o2Level) {
        this.o2Level = o2Level;
    }

    public double getMethaneLevel() {
        return methaneLevel;
    }

    public void setMethaneLevel(double methaneLevel) {
        this.methaneLevel = methaneLevel;
    }

    public double getPm25() {
        return pm25;
    }

    public void setPm25(double pm25) {
        this.pm25 = pm25;
    }

    public double getPm10() {
        return pm10;
    }

    public void setPm10(double pm10) {
        this.pm10 = pm10;
    }

    public double getNoiseLevel() {
        return noiseLevel;
    }

    public void setNoiseLevel(double noiseLevel) {
        this.noiseLevel = noiseLevel;
    }

    public double getVoltage1() {
        return voltage1;
    }

    public void setVoltage1(double voltage1) {
        this.voltage1 = voltage1;
    }

    public double getVoltage2() {
        return voltage2;
    }

    public void setVoltage2(double voltage2) {
        this.voltage2 = voltage2;
    }

    public double getVoltage3() {
        return voltage3;
    }

    public void setVoltage3(double voltage3) {
        this.voltage3 = voltage3;
    }

    public double getVoltage4() {
        return voltage4;
    }

    public void setVoltage4(double voltage4) {
        this.voltage4 = voltage4;
    }

    public double getVoltage5() {
        return voltage5;
    }

    public void setVoltage5(double voltage5) {
        this.voltage5 = voltage5;
    }

    public double getVoltage6() {
        return voltage6;
    }

    public void setVoltage6(double voltage6) {
        this.voltage6 = voltage6;
    }

    public double getVoltage7() {
        return voltage7;
    }

    public void setVoltage7(double voltage7) {
        this.voltage7 = voltage7;
    }

    public double getVoltage8() {
        return voltage8;
    }

    public void setVoltage8(double voltage8) {
        this.voltage8 = voltage8;
    }

    public double getVoltage9() {
        return voltage9;
    }

    public void setVoltage9(double voltage9) {
        this.voltage9 = voltage9;
    }

    public double getVoltage10() {
        return voltage10;
    }

    public void setVoltage10(double voltage10) {
        this.voltage10 = voltage10;
    }

    public double getCurrent1() {
        return current1;
    }

    public void setCurrent1(double current1) {
        this.current1 = current1;
    }

    public double getCurrent2() {
        return current2;
    }

    public void setCurrent2(double current2) {
        this.current2 = current2;
    }

    public double getCurrent3() {
        return current3;
    }

    public void setCurrent3(double current3) {
        this.current3 = current3;
    }

    public double getCurrent4() {
        return current4;
    }

    public void setCurrent4(double current4) {
        this.current4 = current4;
    }

    public double getCurrent5() {
        return current5;
    }

    public void setCurrent5(double current5) {
        this.current5 = current5;
    }

    public double getCurrent6() {
        return current6;
    }

    public void setCurrent6(double current6) {
        this.current6 = current6;
    }

    public double getCurrent7() {
        return current7;
    }

    public void setCurrent7(double current7) {
        this.current7 = current7;
    }

    public double getCurrent8() {
        return current8;
    }

    public void setCurrent8(double current8) {
        this.current8 = current8;
    }

    public double getCurrent9() {
        return current9;
    }

    public void setCurrent9(double current9) {
        this.current9 = current9;
    }

    public double getCurrent10() {
        return current10;
    }

    public void setCurrent10(double current10) {
        this.current10 = current10;
    }

    public double getPower1() {
        return power1;
    }

    public void setPower1(double power1) {
        this.power1 = power1;
    }

    public double getPower2() {
        return power2;
    }

    public void setPower2(double power2) {
        this.power2 = power2;
    }

    public double getPower3() {
        return power3;
    }

    public void setPower3(double power3) {
        this.power3 = power3;
    }

    public double getPower4() {
        return power4;
    }

    public void setPower4(double power4) {
        this.power4 = power4;
    }

    public double getPower5() {
        return power5;
    }

    public void setPower5(double power5) {
        this.power5 = power5;
    }

    public double getEnergy1() {
        return energy1;
    }

    public void setEnergy1(double energy1) {
        this.energy1 = energy1;
    }

    public double getEnergy2() {
        return energy2;
    }

    public void setEnergy2(double energy2) {
        this.energy2 = energy2;
    }

    public double getEnergy3() {
        return energy3;
    }

    public void setEnergy3(double energy3) {
        this.energy3 = energy3;
    }

    public double getEnergy4() {
        return energy4;
    }

    public void setEnergy4(double energy4) {
        this.energy4 = energy4;
    }

    public double getEnergy5() {
        return energy5;
    }

    public void setEnergy5(double energy5) {
        this.energy5 = energy5;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getAltitudeGps() {
        return altitudeGps;
    }

    public void setAltitudeGps(double altitudeGps) {
        this.altitudeGps = altitudeGps;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getDirection() {
        return direction;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public double getSatelliteCount() {
        return satelliteCount;
    }

    public void setSatelliteCount(double satelliteCount) {
        this.satelliteCount = satelliteCount;
    }

    public double getHdop() {
        return hdop;
    }

    public void setHdop(double hdop) {
        this.hdop = hdop;
    }

    public double getVdop() {
        return vdop;
    }

    public void setVdop(double vdop) {
        this.vdop = vdop;
    }

    public double getPdop() {
        return pdop;
    }

    public void setPdop(double pdop) {
        this.pdop = pdop;
    }

    public double getGpsAccuracy() {
        return gpsAccuracy;
    }

    public void setGpsAccuracy(double gpsAccuracy) {
        this.gpsAccuracy = gpsAccuracy;
    }

    public double getGpsTimestamp() {
        return gpsTimestamp;
    }

    public void setGpsTimestamp(double gpsTimestamp) {
        this.gpsTimestamp = gpsTimestamp;
    }

    public double getFixStatus() {
        return fixStatus;
    }

    public void setFixStatus(double fixStatus) {
        this.fixStatus = fixStatus;
    }

    public double getGroundSpeed() {
        return groundSpeed;
    }

    public void setGroundSpeed(double groundSpeed) {
        this.groundSpeed = groundSpeed;
    }

    public double getClimbRate() {
        return climbRate;
    }

    public void setClimbRate(double climbRate) {
        this.climbRate = climbRate;
    }

    public double getHeading() {
        return heading;
    }

    public void setHeading(double heading) {
        this.heading = heading;
    }

    public double getAccelerationX() {
        return accelerationX;
    }

    public void setAccelerationX(double accelerationX) {
        this.accelerationX = accelerationX;
    }

    public double getAccelerationY() {
        return accelerationY;
    }

    public void setAccelerationY(double accelerationY) {
        this.accelerationY = accelerationY;
    }

    public double getAccelerationZ() {
        return accelerationZ;
    }

    public void setAccelerationZ(double accelerationZ) {
        this.accelerationZ = accelerationZ;
    }

    public double getGyroX() {
        return gyroX;
    }

    public void setGyroX(double gyroX) {
        this.gyroX = gyroX;
    }

    public double getGyroY() {
        return gyroY;
    }

    public void setGyroY(double gyroY) {
        this.gyroY = gyroY;
    }

    public double getGyroZ() {
        return gyroZ;
    }

    public void setGyroZ(double gyroZ) {
        this.gyroZ = gyroZ;
    }

    public double getMagnetometerX() {
        return magnetometerX;
    }

    public void setMagnetometerX(double magnetometerX) {
        this.magnetometerX = magnetometerX;
    }

    public double getMagnetometerY() {
        return magnetometerY;
    }

    public void setMagnetometerY(double magnetometerY) {
        this.magnetometerY = magnetometerY;
    }

    public double getMagnetometerZ() {
        return magnetometerZ;
    }

    public void setMagnetometerZ(double magnetometerZ) {
        this.magnetometerZ = magnetometerZ;
    }

    public double getStepCount() {
        return stepCount;
    }

    public void setStepCount(double stepCount) {
        this.stepCount = stepCount;
    }

    public double getStrideLength() {
        return strideLength;
    }

    public void setStrideLength(double strideLength) {
        this.strideLength = strideLength;
    }

    public double getMotionType() {
        return motionType;
    }

    public void setMotionType(double motionType) {
        this.motionType = motionType;
    }

    public double getOrientation() {
        return orientation;
    }

    public void setOrientation(double orientation) {
        this.orientation = orientation;
    }

    public double getVibrationLevel() {
        return vibrationLevel;
    }

    public void setVibrationLevel(double vibrationLevel) {
        this.vibrationLevel = vibrationLevel;
    }

    public double getAngularVelocity() {
        return angularVelocity;
    }

    public void setAngularVelocity(double angularVelocity) {
        this.angularVelocity = angularVelocity;
    }

    public double getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(double heartRate) {
        this.heartRate = heartRate;
    }

    public double getSpo2() {
        return spo2;
    }

    public void setSpo2(double spo2) {
        this.spo2 = spo2;
    }

    public double getEcg() {
        return ecg;
    }

    public void setEcg(double ecg) {
        this.ecg = ecg;
    }

    public double getRespirationRate() {
        return respirationRate;
    }

    public void setRespirationRate(double respirationRate) {
        this.respirationRate = respirationRate;
    }

    public double getBodyTemp() {
        return bodyTemp;
    }

    public void setBodyTemp(double bodyTemp) {
        this.bodyTemp = bodyTemp;
    }

    public double getBloodPressureSystolic() {
        return bloodPressureSystolic;
    }

    public void setBloodPressureSystolic(double bloodPressureSystolic) {
        this.bloodPressureSystolic = bloodPressureSystolic;
    }

    public double getBloodPressureDiastolic() {
        return bloodPressureDiastolic;
    }

    public void setBloodPressureDiastolic(double bloodPressureDiastolic) {
        this.bloodPressureDiastolic = bloodPressureDiastolic;
    }

    public double getGlucoseLevel() {
        return glucoseLevel;
    }

    public void setGlucoseLevel(double glucoseLevel) {
        this.glucoseLevel = glucoseLevel;
    }

    public double getStressIndex() {
        return stressIndex;
    }

    public void setStressIndex(double stressIndex) {
        this.stressIndex = stressIndex;
    }

    public double getFatigueLevel() {
        return fatigueLevel;
    }

    public void setFatigueLevel(double fatigueLevel) {
        this.fatigueLevel = fatigueLevel;
    }

    public double getHydrationLevel() {
        return hydrationLevel;
    }

    public void setHydrationLevel(double hydrationLevel) {
        this.hydrationLevel = hydrationLevel;
    }

    public double getSkinConductance() {
        return skinConductance;
    }

    public void setSkinConductance(double skinConductance) {
        this.skinConductance = skinConductance;
    }

    public double getSleepStage() {
        return sleepStage;
    }

    public void setSleepStage(double sleepStage) {
        this.sleepStage = sleepStage;
    }

    public double getMuscleActivity() {
        return muscleActivity;
    }

    public void setMuscleActivity(double muscleActivity) {
        this.muscleActivity = muscleActivity;
    }

    public double getBrainWaves() {
        return brainWaves;
    }

    public void setBrainWaves(double brainWaves) {
        this.brainWaves = brainWaves;
    }

    public double getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(double deviceId) {
        this.deviceId = deviceId;
    }

    public double getFirmwareVersion() {
        return firmwareVersion;
    }

    public void setFirmwareVersion(double firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public double getHardwareVersion() {
        return hardwareVersion;
    }

    public void setHardwareVersion(double hardwareVersion) {
        this.hardwareVersion = hardwareVersion;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public double getChargingStatus() {
        return chargingStatus;
    }

    public void setChargingStatus(double chargingStatus) {
        this.chargingStatus = chargingStatus;
    }

    public double getSignalStrength() {
        return signalStrength;
    }

    public void setSignalStrength(double signalStrength) {
        this.signalStrength = signalStrength;
    }

    public double getConnectionType() {
        return connectionType;
    }

    public void setConnectionType(double connectionType) {
        this.connectionType = connectionType;
    }

    public double getUptime() {
        return uptime;
    }

    public void setUptime(double uptime) {
        this.uptime = uptime;
    }

    public double getMemoryUsage() {
        return memoryUsage;
    }

    public void setMemoryUsage(double memoryUsage) {
        this.memoryUsage = memoryUsage;
    }

    public double getCpuUsage() {
        return cpuUsage;
    }

    public void setCpuUsage(double cpuUsage) {
        this.cpuUsage = cpuUsage;
    }

    public double getDiskUsage() {
        return diskUsage;
    }

    public void setDiskUsage(double diskUsage) {
        this.diskUsage = diskUsage;
    }

    public double getTemperatureInternal() {
        return temperatureInternal;
    }

    public void setTemperatureInternal(double temperatureInternal) {
        this.temperatureInternal = temperatureInternal;
    }

    public double getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(double errorCode) {
        this.errorCode = errorCode;
    }

    public double getWarningCode() {
        return warningCode;
    }

    public void setWarningCode(double warningCode) {
        this.warningCode = warningCode;
    }

    public double getResetCount() {
        return resetCount;
    }

    public void setResetCount(double resetCount) {
        this.resetCount = resetCount;
    }

    public double getWatchdogStatus() {
        return watchdogStatus;
    }

    public void setWatchdogStatus(double watchdogStatus) {
        this.watchdogStatus = watchdogStatus;
    }

    public double getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(double logLevel) {
        this.logLevel = logLevel;
    }

    public double getConfigVersion() {
        return configVersion;
    }

    public void setConfigVersion(double configVersion) {
        this.configVersion = configVersion;
    }

    public double getDeviceMode() {
        return deviceMode;
    }

    public void setDeviceMode(double deviceMode) {
        this.deviceMode = deviceMode;
    }

    public double getSessionId() {
        return sessionId;
    }

    public void setSessionId(double sessionId) {
        this.sessionId = sessionId;
    }

    public double getParam116() {
        return param116;
    }

    public void setParam116(double param116) {
        this.param116 = param116;
    }

    public double getParam117() {
        return param117;
    }

    public void setParam117(double param117) {
        this.param117 = param117;
    }

    public double getParam118() {
        return param118;
    }

    public void setParam118(double param118) {
        this.param118 = param118;
    }

    public double getParam119() {
        return param119;
    }

    public void setParam119(double param119) {
        this.param119 = param119;
    }

    public double getParam120() {
        return param120;
    }

    public void setParam120(double param120) {
        this.param120 = param120;
    }

    public double getParam121() {
        return param121;
    }

    public void setParam121(double param121) {
        this.param121 = param121;
    }

    public double getParam122() {
        return param122;
    }

    public void setParam122(double param122) {
        this.param122 = param122;
    }

    public double getParam123() {
        return param123;
    }

    public void setParam123(double param123) {
        this.param123 = param123;
    }

    public double getParam124() {
        return param124;
    }

    public void setParam124(double param124) {
        this.param124 = param124;
    }

    public double getParam125() {
        return param125;
    }

    public void setParam125(double param125) {
        this.param125 = param125;
    }

    public double getParam126() {
        return param126;
    }

    public void setParam126(double param126) {
        this.param126 = param126;
    }

    public double getParam127() {
        return param127;
    }

    public void setParam127(double param127) {
        this.param127 = param127;
    }

    public double getParam128() {
        return param128;
    }

    public void setParam128(double param128) {
        this.param128 = param128;
    }

    public double getParam129() {
        return param129;
    }

    public void setParam129(double param129) {
        this.param129 = param129;
    }

    public double getParam130() {
        return param130;
    }

    public void setParam130(double param130) {
        this.param130 = param130;
    }

    public double getParam131() {
        return param131;
    }

    public void setParam131(double param131) {
        this.param131 = param131;
    }

    public double getParam132() {
        return param132;
    }

    public void setParam132(double param132) {
        this.param132 = param132;
    }

    public double getParam133() {
        return param133;
    }

    public void setParam133(double param133) {
        this.param133 = param133;
    }

    public double getParam134() {
        return param134;
    }

    public void setParam134(double param134) {
        this.param134 = param134;
    }

    public double getParam135() {
        return param135;
    }

    public void setParam135(double param135) {
        this.param135 = param135;
    }

    public double getParam136() {
        return param136;
    }

    public void setParam136(double param136) {
        this.param136 = param136;
    }

    public double getParam137() {
        return param137;
    }

    public void setParam137(double param137) {
        this.param137 = param137;
    }

    public double getParam138() {
        return param138;
    }

    public void setParam138(double param138) {
        this.param138 = param138;
    }

    public double getParam139() {
        return param139;
    }

    public void setParam139(double param139) {
        this.param139 = param139;
    }

    public double getParam140() {
        return param140;
    }

    public void setParam140(double param140) {
        this.param140 = param140;
    }

    public double getParam141() {
        return param141;
    }

    public void setParam141(double param141) {
        this.param141 = param141;
    }

    public double getParam142() {
        return param142;
    }

    public void setParam142(double param142) {
        this.param142 = param142;
    }

    public double getParam143() {
        return param143;
    }

    public void setParam143(double param143) {
        this.param143 = param143;
    }

    public double getParam144() {
        return param144;
    }

    public void setParam144(double param144) {
        this.param144 = param144;
    }

    public double getParam145() {
        return param145;
    }

    public void setParam145(double param145) {
        this.param145 = param145;
    }

    public double getParam146() {
        return param146;
    }

    public void setParam146(double param146) {
        this.param146 = param146;
    }

    public double getParam147() {
        return param147;
    }

    public void setParam147(double param147) {
        this.param147 = param147;
    }

    public double getParam148() {
        return param148;
    }

    public void setParam148(double param148) {
        this.param148 = param148;
    }

    public double getParam149() {
        return param149;
    }

    public void setParam149(double param149) {
        this.param149 = param149;
    }

    public double getParam150() {
        return param150;
    }

    public void setParam150(double param150) {
        this.param150 = param150;
    }

    public double getParam151() {
        return param151;
    }

    public void setParam151(double param151) {
        this.param151 = param151;
    }

    public double getParam152() {
        return param152;
    }

    public void setParam152(double param152) {
        this.param152 = param152;
    }

    public double getParam153() {
        return param153;
    }

    public void setParam153(double param153) {
        this.param153 = param153;
    }

    public double getParam154() {
        return param154;
    }

    public void setParam154(double param154) {
        this.param154 = param154;
    }

    public double getParam155() {
        return param155;
    }

    public void setParam155(double param155) {
        this.param155 = param155;
    }

    public double getParam156() {
        return param156;
    }

    public void setParam156(double param156) {
        this.param156 = param156;
    }

    public double getParam157() {
        return param157;
    }

    public void setParam157(double param157) {
        this.param157 = param157;
    }

    public double getParam158() {
        return param158;
    }

    public void setParam158(double param158) {
        this.param158 = param158;
    }

    public double getParam159() {
        return param159;
    }

    public void setParam159(double param159) {
        this.param159 = param159;
    }

    public double getParam160() {
        return param160;
    }

    public void setParam160(double param160) {
        this.param160 = param160;
    }

    public double getParam161() {
        return param161;
    }

    public void setParam161(double param161) {
        this.param161 = param161;
    }

    public double getParam162() {
        return param162;
    }

    public void setParam162(double param162) {
        this.param162 = param162;
    }

    public double getParam163() {
        return param163;
    }

    public void setParam163(double param163) {
        this.param163 = param163;
    }

    public double getParam164() {
        return param164;
    }

    public void setParam164(double param164) {
        this.param164 = param164;
    }

    public double getParam165() {
        return param165;
    }

    public void setParam165(double param165) {
        this.param165 = param165;
    }

    public double getParam166() {
        return param166;
    }

    public void setParam166(double param166) {
        this.param166 = param166;
    }

    public double getParam167() {
        return param167;
    }

    public void setParam167(double param167) {
        this.param167 = param167;
    }

    public double getParam168() {
        return param168;
    }

    public void setParam168(double param168) {
        this.param168 = param168;
    }

    public double getParam169() {
        return param169;
    }

    public void setParam169(double param169) {
        this.param169 = param169;
    }

    public double getParam170() {
        return param170;
    }

    public void setParam170(double param170) {
        this.param170 = param170;
    }

    public double getParam171() {
        return param171;
    }

    public void setParam171(double param171) {
        this.param171 = param171;
    }

    public double getParam172() {
        return param172;
    }

    public void setParam172(double param172) {
        this.param172 = param172;
    }

    public double getParam173() {
        return param173;
    }

    public void setParam173(double param173) {
        this.param173 = param173;
    }

    public double getParam174() {
        return param174;
    }

    public void setParam174(double param174) {
        this.param174 = param174;
    }

    public double getParam175() {
        return param175;
    }

    public void setParam175(double param175) {
        this.param175 = param175;
    }

    public double getParam176() {
        return param176;
    }

    public void setParam176(double param176) {
        this.param176 = param176;
    }

    public double getParam177() {
        return param177;
    }

    public void setParam177(double param177) {
        this.param177 = param177;
    }

    public double getParam178() {
        return param178;
    }

    public void setParam178(double param178) {
        this.param178 = param178;
    }

    public double getParam179() {
        return param179;
    }

    public void setParam179(double param179) {
        this.param179 = param179;
    }

    public double getParam180() {
        return param180;
    }

    public void setParam180(double param180) {
        this.param180 = param180;
    }

    public double getParam181() {
        return param181;
    }

    public void setParam181(double param181) {
        this.param181 = param181;
    }

    public double getParam182() {
        return param182;
    }

    public void setParam182(double param182) {
        this.param182 = param182;
    }

    public double getParam183() {
        return param183;
    }

    public void setParam183(double param183) {
        this.param183 = param183;
    }

    public double getParam184() {
        return param184;
    }

    public void setParam184(double param184) {
        this.param184 = param184;
    }

    public double getParam185() {
        return param185;
    }

    public void setParam185(double param185) {
        this.param185 = param185;
    }

    public double getParam186() {
        return param186;
    }

    public void setParam186(double param186) {
        this.param186 = param186;
    }

    public double getParam187() {
        return param187;
    }

    public void setParam187(double param187) {
        this.param187 = param187;
    }

    public double getParam188() {
        return param188;
    }

    public void setParam188(double param188) {
        this.param188 = param188;
    }

    public double getParam189() {
        return param189;
    }

    public void setParam189(double param189) {
        this.param189 = param189;
    }

    public double getParam190() {
        return param190;
    }

    public void setParam190(double param190) {
        this.param190 = param190;
    }

    public double getParam191() {
        return param191;
    }

    public void setParam191(double param191) {
        this.param191 = param191;
    }

    public double getParam192() {
        return param192;
    }

    public void setParam192(double param192) {
        this.param192 = param192;
    }

    public double getParam193() {
        return param193;
    }

    public void setParam193(double param193) {
        this.param193 = param193;
    }

    public double getParam194() {
        return param194;
    }

    public void setParam194(double param194) {
        this.param194 = param194;
    }

    public double getParam195() {
        return param195;
    }

    public void setParam195(double param195) {
        this.param195 = param195;
    }

    public double getParam196() {
        return param196;
    }

    public void setParam196(double param196) {
        this.param196 = param196;
    }

    public double getParam197() {
        return param197;
    }

    public void setParam197(double param197) {
        this.param197 = param197;
    }

    public double getParam198() {
        return param198;
    }

    public void setParam198(double param198) {
        this.param198 = param198;
    }

    public double getParam199() {
        return param199;
    }

    public void setParam199(double param199) {
        this.param199 = param199;
    }

    public double getParam200() {
        return param200;
    }

    public void setParam200(double param200) {
        this.param200 = param200;
    }
    //	@Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String sensorId;
//    private Double temperature;
//    private Instant timestamp;
// 
//    public SensorReading(String sensorId, Double temperature, Instant timestamp) {
//        this.sensorId = sensorId;
//        this.temperature = temperature;
//        this.timestamp = timestamp;
//    }
}
