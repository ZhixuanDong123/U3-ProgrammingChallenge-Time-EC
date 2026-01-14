package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    private int hour;
    private int minute;
    private int second;
    //CONSTRUCTOR HERE
    public Time(int hour, int minute, int second){
        if (second >= 60){
            minute += second / 60;
            second %= 60;
        }
        if (minute >= 60){
            hour += minute / 60;
            minute %= 60;
        }
        if (hour >= 24){
            hour %= 24;
        }
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }
    //constructure should take in 3 parameters (int hour, int minute, int seconds)


    //GETTERS 
    public int getHour(){
        return hour;
    }
    public int getMinute(){
        return minute;
    }
    public int getSecond(){
        return second;
    }

    public String info(){
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }


    public void tick(){
        second++;
        if (second >= 60){
            second = 0;
            minute++;
            if (minute >= 60){
                minute = 0;
                hour++;
                if (hour >= 24){
                    hour = 0;
                }
            }
        }
    }


    public void add(Time time2){
        this.second += time2.getSecond();
        this.minute += time2.getMinute();
        this.hour += time2.getHour();
        if (second >= 60){
            minute += second / 60;
            second %= 60;
        }
        if (minute >= 60){
            hour += minute / 60;
            minute %= 60;
        }
        if (hour >= 24){
            hour %= 24;
        }
    }
}

