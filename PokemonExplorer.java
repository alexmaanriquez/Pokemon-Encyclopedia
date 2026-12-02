import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import org.json.JSONObject;
import org.json.JSONArray;

public class PokemonExplorer {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Pokemon Encyclopedia & Discovery!");

        int choice = 0;

        while (choice != 3) {

            displayMenu();

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter a Pokemon name or ID: ");
                String pokemonName = input.nextLine();

                JSONObject pokemon = getPokemon(pokemonName);

                if (pokemon != null) {
                    displayPokemon(pokemon);
                }

            } else if (choice == 2) {

                System.out.print("Enter the first Pokemon: ");
                String firstName = input.nextLine();

                System.out.print("Enter the second Pokemon: ");
                String secondName = input.nextLine();

                JSONObject firstPokemon = getPokemon(firstName);
                JSONObject secondPokemon = getPokemon(secondName);

                if (firstPokemon != null && secondPokemon != null) {
                    comparePokemon(firstPokemon, secondPokemon);
                }

            } else if (choice == 3) {

                System.out.println("Thank you for using Pokemon Explorer!");

            } else {

                System.out.println("Invalid choice. Please try again.");

            }
        }

        input.close();
    }

    // Displays the program menu
    public static void displayMenu() {

        System.out.println("\n===== POKEMON EXPLORER =====");
        System.out.println("1. Search for a Pokemon");
        System.out.println("2. Compare two Pokemon");
        System.out.println("3. Exit");

    }

    // Retrieves Pokemon data from the PokeAPI
    public static JSONObject getPokemon(String pokemonName)
            throws Exception {

        String url = "https://pokeapi.co/api/v2/pokemon/"
                + pokemonName.toLowerCase().trim().replace(" ", "-");

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() == 200) {

            return new JSONObject(response.body());

        } else {

            System.out.println("Pokemon not found: " + pokemonName);
            return null;

        }
    }

    // Displays information about a Pokemon
    public static void displayPokemon(JSONObject pokemon) {

        System.out.println("\n===== POKEMON INFORMATION =====");

        System.out.println("Name: " +
                pokemon.getString("name"));

        System.out.println("ID: " +
                pokemon.getInt("id"));

        System.out.println("Height: " +
                (pokemon.getInt("height") / 10.0) + " meters");

        System.out.println("Weight: " +
                (pokemon.getInt("weight") / 10.0) + " kilograms");

        JSONArray types = pokemon.getJSONArray("types");

        System.out.print("Types: ");

        for (int i = 0; i < types.length(); i++) {

            JSONObject type = types.getJSONObject(i);
            JSONObject typeInfo = type.getJSONObject("type");

            System.out.print(typeInfo.getString("name") + " ");

        }

        System.out.println();

        JSONArray abilities = pokemon.getJSONArray("abilities");

        System.out.print("Abilities: ");

        for (int i = 0; i < abilities.length(); i++) {

            JSONObject ability = abilities.getJSONObject(i);
            JSONObject abilityInfo = ability.getJSONObject("ability");

            System.out.print(abilityInfo.getString("name") + " ");

        }

        System.out.println("\n\n===== BASE STATS =====");

        int[] stats = getPokemonStats(pokemon);

        String[] statNames = {
            "HP",
            "Attack",
            "Defense",
            "Special Attack",
            "Special Defense",
            "Speed"
        };

        for (int i = 0; i < stats.length; i++) {

            System.out.println(statNames[i] + ": " + stats[i]);

        }

        System.out.println("Total Base Stats: " +
                calculateTotalStats(stats));

    }

    // Retrieves the base stats from the Pokemon data
    public static int[] getPokemonStats(JSONObject pokemon) {

        JSONArray statsArray = pokemon.getJSONArray("stats");

        int[] stats = new int[6];

        for (int i = 0; i < statsArray.length(); i++) {

            JSONObject stat = statsArray.getJSONObject(i);

            stats[i] = stat.getInt("base_stat");

        }

        return stats;
    }

    // Calculates the total base stats
    public static int calculateTotalStats(int[] stats) {

        int total = 0;

        for (int i = 0; i < stats.length; i++) {

            total += stats[i];

        }

        return total;
    }

    // Compares the base stats of two Pokemon
    public static void comparePokemon(
            JSONObject firstPokemon,
            JSONObject secondPokemon) {

        System.out.println("\n===== POKEMON COMPARISON =====");

        int[] firstStats = getPokemonStats(firstPokemon);
        int[] secondStats = getPokemonStats(secondPokemon);

        int firstTotal = calculateTotalStats(firstStats);
        int secondTotal = calculateTotalStats(secondStats);

        String firstName = firstPokemon.getString("name");
        String secondName = secondPokemon.getString("name");

        System.out.println("\n" + firstName + ": " + firstTotal);
        System.out.println(secondName + ": " + secondTotal);

        if (firstTotal > secondTotal) {

            System.out.println(firstName +
                    " has the higher total base stats!");

        } else if (secondTotal > firstTotal) {

            System.out.println(secondName +
                    " has the higher total base stats!");

        } else {

            System.out.println("Both Pokemon have equal total base stats!");

        }

    }
}
