package com.api.tp3;

import com.api.tp3.models.*;
import com.api.tp3.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

        private final CancionRepository cancionRepository;
        private final ArtistaRepository artistaRepository;
        private final AlbumRepository albumRepository;
        private final ProductoraRepository productoraRepository;

        public DataLoader(CancionRepository cancionRepository, ArtistaRepository artistaRepository,
                        AlbumRepository albumRepository, ProductoraRepository productoraRepository) {
                this.cancionRepository = cancionRepository;
                this.artistaRepository = artistaRepository;
                this.albumRepository = albumRepository;
                this.productoraRepository = productoraRepository;
        }

        @Override
        public void run(String... args) {

                // ── Productoras ───────────────────────────────────────
                Productora sony = new Productora("1", "Sony Music", "USA");
                Productora tvp = new Productora("2", "The Vanished People", "USA");
                productoraRepository.save(sony);
                productoraRepository.save(tvp);

                // ── Artistas ──────────────────────────────────────────
                Artista arcticMonkeys = new Artista("1", "Arctic Monkeys", "Inglesa", sony);
                Artista michaelJackson = new Artista("2", "Michael Jackson", "Americana", sony);
                Artista coldplay = new Artista("3", "Coldplay", "Inglesa", sony);
                Artista kovenWei = new Artista("4", "Koven Wei", "Japonesa", tvp);
                artistaRepository.save(arcticMonkeys);
                artistaRepository.save(michaelJackson);
                artistaRepository.save(coldplay);
                artistaRepository.save(kovenWei);

                // ── Albums ────────────────────────────────────────────
                Album am = new Album("1", "AM", LocalDate.of(2013, 9, 9), arcticMonkeys, sony);
                Album thriller = new Album("2", "Thriller", LocalDate.of(1982, 11, 30), michaelJackson, sony);
                Album angel = new Album("3", "Angel", LocalDate.of(2021, 3, 15), kovenWei, tvp);
                Album parachutes = new Album("4", "Parachutes", LocalDate.of(2000, 7, 10), coldplay, sony);
                albumRepository.save(am);
                albumRepository.save(thriller);
                albumRepository.save(angel);
                albumRepository.save(parachutes);

                // ── Canciones ─────────────────────────────────────────
                cancionRepository.save(new Cancion("1", "Do I Wanna Know?", arcticMonkeys, am,
                                Cancion.Genero.ROCK, 272, 4.9, LocalDate.of(2013, 6, 19)));
                cancionRepository.save(new Cancion("2", "R U Mine?", arcticMonkeys, am,
                                Cancion.Genero.ROCK, 201, 4.7, LocalDate.of(2013, 2, 26)));
                cancionRepository.save(new Cancion("3", "Why'd You Only Call Me When You're High?", arcticMonkeys, am,
                                Cancion.Genero.ROCK, 183, 4.5, LocalDate.of(2013, 9, 9)));
                cancionRepository.save(new Cancion("4", "Thriller", michaelJackson, thriller,
                                Cancion.Genero.POP, 358, 4.8, LocalDate.of(1982, 11, 30)));
                cancionRepository.save(new Cancion("5", "Billie Jean", michaelJackson, thriller,
                                Cancion.Genero.POP, 294, 4.9, LocalDate.of(1982, 11, 30)));
                cancionRepository.save(new Cancion("7", "Angel of Mine", kovenWei, angel,
                                Cancion.Genero.ELECTRONICA, 214, 4.6, LocalDate.of(2021, 3, 15)));
                cancionRepository.save(new Cancion("8", "Dusk", kovenWei, angel,
                                Cancion.Genero.ELECTRONICA, 198, 4.4, LocalDate.of(2021, 3, 15)));
                cancionRepository.save(new Cancion("9", "Hitori", kovenWei, angel,
                                Cancion.Genero.ELECTRONICA, 210, 4.7, LocalDate.of(2021, 3, 15)));
                cancionRepository.save(new Cancion("10", "Beat of Angels", kovenWei, angel,
                                Cancion.Genero.ELECTRONICA, 225, 4.5, LocalDate.of(2021, 3, 15)));
                cancionRepository.save(new Cancion("11", "Yellow", coldplay, parachutes,
                                Cancion.Genero.ROCK, 269, 4.8, LocalDate.of(2000, 6, 26)));
                cancionRepository.save(new Cancion("12", "Trouble", coldplay, parachutes,
                                Cancion.Genero.ROCK, 270, 4.6, LocalDate.of(2000, 7, 10)));
                cancionRepository.save(new Cancion("13", "Shiver", coldplay, parachutes,
                                Cancion.Genero.ROCK, 300, 4.5, LocalDate.of(2000, 7, 10)));
        }
}