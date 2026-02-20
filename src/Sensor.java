public class Sensor {
    private String location;
    private double reading;
    public Sensor(String location, double reading) {
        this.location = location;
        if (reading < -50 || reading > 50) this.reading = 0.0;
        else this.reading = reading;
    }
    public void setLocation(String location) {
        this.location=location;
    }
    public void setReading (double reading) {
        this.reading= reading;
    }
    public String getLocation() {
        return location;
    }
    public double getReading() {
        return reading;
    }

}
