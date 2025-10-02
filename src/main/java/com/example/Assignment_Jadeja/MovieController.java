package com.example.Assignment_Jadeja;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MovieController {
    //List to store all the movies temporarily
    private List<Movie> movies = new ArrayList<>();

    //Constructor to initialize the movie list
    public MovieController() {
        movies.add(new Movie("Chaal Jeevi Laiye!", 2019, "A heartwarming father-son road trip drama.", 9));
        movies.add(new Movie("Hellaro", 2019, "A period drama about women's empowerment, winner of National Award.", 10));
        movies.add(new Movie("Kevi Rite Jaish", 2012, "A satirical comedy about the craze for US visas.", 8));
        movies.add(new Movie("Wrong Side Raju", 2016, "Thriller based on a hit-and-run incident.", 9));
        movies.add(new Movie("Bey Yaar", 2014, "A story of friendship set in Ahmedabad.", 8));
        movies.add(new Movie("Love Ni Bhavai", 2017, "Romantic drama with a love triangle.", 8));
        movies.add(new Movie("Reva (Dharam Yug)", 2018, "A spiritual journey inspired by the novel Tatvamasi.", 9));
        movies.add(new Movie("Shu Thayu?", 2018, "A groom loses his memory before his wedding.", 7));
        movies.add(new Movie("Gujjubhai the Great", 2015, "A family comedy with classic Gujarati humor.", 7));
        movies.add(new Movie("Chello Divas", 2015, "Campus comedy about the lives of eight friends.", 8));
        movies.add(new Movie("Sharato Lagu", 2018, "Romantic drama with unique conditions in love.", 8));
        movies.add(new Movie("Ventilator", 2018, "Emotional family drama based on relationships.", 8));
        movies.add(new Movie("Montu Ni Bittu", 2019, "A childhood friendship slowly turns into love.", 8));
        movies.add(new Movie("Karsandas Pay & Use", 2017, "Comedy-drama about love blooming at a pay-and-use toilet.", 7));
        movies.add(new Movie("Golkeri", 2020, "A family comedy exploring modern relationships.", 8));
        movies.add(new Movie("Dhh", 2017, "Children's film about magic and imagination.", 9));
        movies.add(new Movie("Fakt Mahilao Maate", 2022, "A women-centric comedy-drama with a unique twist.", 8));
        movies.add(new Movie("3 Ekka", 2023, "Comedy about three friends trying to make quick money.", 7));
        movies.add(new Movie("Duniyadari", 2017, "Romantic drama based on youth and friendship.", 8));
        movies.add(new Movie("Hu Tu Tu Tu – Aavi Ramat Ni Rutu", 2016, "Youth-oriented drama revolving around modern Gujarat.", 7));

    }

    //Read API to get the list of all movies
    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return movies;
    }

    //Update API to update details of any existing movie by index
    @PutMapping("/movies/{index}")
    public String updateMovie(@PathVariable int index, @RequestBody Movie updatedMovie) {
        if (index >= 0 && index < movies.size()) {
            movies.set(index, updatedMovie);
            return "Movie updated!";
        } else {
            return "Invalid movie index.";
        }
    }

    //Delete API to remove a movie from the list by index
    @DeleteMapping("/movies/{index}")
    public String deleteMovie(@PathVariable int index) {
        if (index >= 0 && index < movies.size()) {
            movies.remove(index);
            return "Movie deleted!";
        } else {
            return "Invalid movie index.";
        }
    }

    //Create API to insert a new movie into the list
    @PostMapping("/movies")
    public String addMovie(@RequestBody Movie newMovie) {
        movies.add(newMovie);
        return "Movie added!";
    }
}
