package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "shows")
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "show_gen")
    @TableGenerator(name = "show_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "show_id", allocationSize = 1)
    private int showId;

    private int movieId;
    private int theatreId;
    private String showDate;
    private String showTime;
    private double ticketPrice;
    private int totalSeats;
    private int availableSeats;

    // Seat map stored as string "00000,00000,00000,00000,00000"
    // '0' = available, '1' = booked - same 5x5 grid logic as original
    @Column(length = 50)
    private String seatMap;

    private static final int ROWS = 5;
    private static final int COLS = 5;

    public Show() {}

    // Same constructor as original
    public Show(int movieId, int theatreId, String showDate,
                String showTime, double ticketPrice, int totalSeats) {
        this.movieId = movieId;
        this.theatreId = theatreId;
        this.showDate = showDate;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.seatMap = "00000,00000,00000,00000,00000"; // all available
    }

    // Same bookSeat logic as original Show.bookSeat(row, col)
    public boolean bookSeat(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) return false;
        char[][] grid = getSeatGrid();
        if (grid[row][col] == '1') return false;
        grid[row][col] = '1';
        saveSeatGrid(grid);
        return true;
    }

    // Same cancelSeat logic as original
    public void cancelSeat(int row, int col) {
        char[][] grid = getSeatGrid();
        if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
            grid[row][col] = '0';
            saveSeatGrid(grid);
        }
    }

    // Returns seat grid as 2D char array
    public char[][] getSeatGrid() {
        if (seatMap == null || seatMap.isEmpty()) {
            seatMap = "00000,00000,00000,00000,00000";
        }
        char[][] grid = new char[ROWS][COLS];
        String[] rows = seatMap.split(",");
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                grid[i][j] = (i < rows.length && j < rows[i].length()) ? rows[i].charAt(j) : '0';
            }
        }
        return grid;
    }

    // Save grid back to seatMap string
    private void saveSeatGrid(char[][] grid) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROWS; i++) {
            sb.append(new String(grid[i]));
            if (i < ROWS - 1) sb.append(",");
        }
        this.seatMap = sb.toString();
    }

    // Get display-friendly seat map (O/X) same as original displaySeats()
    public String getDisplaySeatMap() {
        char[][] grid = getSeatGrid();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROWS; i++) {
            sb.append("Row ").append(i + 1).append(": ");
            for (int j = 0; j < COLS; j++) {
                sb.append(grid[i][j] == '1' ? " X " : " O ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    // Getters & Setters
    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public int getTheatreId() { return theatreId; }
    public void setTheatreId(int theatreId) { this.theatreId = theatreId; }

    public String getShowDate() { return showDate; }
    public void setShowDate(String showDate) { this.showDate = showDate; }

    public String getShowTime() { return showTime; }
    public void setShowTime(String showTime) { this.showTime = showTime; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public String getSeatMap() { return seatMap; }
    public void setSeatMap(String seatMap) { this.seatMap = seatMap; }
}
