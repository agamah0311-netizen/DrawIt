package com.example.drawit.models;

import java.util.ArrayList;

public class Room
{
    private String roomId;
    private String roomName;
    private String roomPassword;
    private Player host;
    private ArrayList<Player> players;
    private int maxPlayers;
    private int totalRounds;
    private boolean isGameStarted;
    private int currentRound;
}
