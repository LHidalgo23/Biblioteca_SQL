INSERT INTO autor (id_autor, nombre)
VALUES
(1,"Gabriel García Márquez"),
(2,"Miguel de Cervantes"),
(3,"Jane Austen"),
(4,"George Orwell"),
(5,"Isabel Allende"),
(6,"J.K. Rowling"),
(7,"J.R.R. Tolkien"),
(8,"Julio Cortázar"),
(9,"Mario Vargas Llosa"),
(10,"Pablo Neruda");

INSERT INTO libro (id_libro, titulo, publicacion, genero, isbn)
VALUES
(1, 'Cien años de soledad', 1967, 'Realismo mágico', '978-0307474728'),
(2, '1984', 1949, 'Distopía', '978-0451524935'),
(3, 'Don Quijote de la Mancha', 1605, 'Novela clásica', '978-8491050297'),
(4, 'El nombre del viento', 2007, 'Fantasía', '978-8401352836'),
(5, 'La sombra del viento', 2001, 'Misterio histórico', '978-8408172178'),
(6, 'Orgullo y prejuicio', 1813, 'Romance', '978-0141439518'),
(7, 'Crónica de una muerte anunciada', 1981, 'Novela corta', '978-0307388896'),
(8, 'El principito', 1943, 'Fábula', '978-0156013987'),
(9, 'Los juegos del hambre', 2008, 'Ciencia ficción', '978-0439023481'),
(10, 'Rayuela', 1963, 'Narrativa experimental', '978-8437600580');

INSERT INTO usuario (id_usuario, nombre, email)
VALUES
(1, 'Acuña Bolaños, Josué Daniel', 'josue.acuna.bolanos@est.una.ac.cr'),
(2, 'Alvarado Salazar, Luis Diego', 'luis.alvarado.salazar@est.una.ac.cr'),
(3, 'Avilés López, Karen Minards', 'karen.aviles.lopez@est.una.ac.cr'),
(4, 'Barboza Rios, Jesús Alberto', 'jesus.barboza.rios@est.una.ac.cr'),
(5, 'Bermúdez Ureña, Edie Gerardo', 'edie.bermudez.urena@est.una.ac.cr'),
(6, 'Calderón Campos, Alejandro', 'alejandro.calderon.campos@est.una.ac.cr'),
(7, 'Conejo Pearzon, Carlos José', 'carlos.conejo.pearzon@est.una.ac.cr'),
(8, 'Garita Guzmán, José Daniel', 'jose.garita.guzman@est.una.ac.cr'),
(9, 'González Montenegro, María José', 'maria.gonzalez.montenegro@est.una.ac.cr'),
(10, 'Guevara Lostalo, Josué', 'josue.guevara.lostalo@est.una.ac.cr'),
(11, 'Guevara Mora, Aaron José', 'aaron.guevara.mora@est.una.ac.cr'),
(12, 'Hidalgo Calvo, Luis Emilio', 'luis.hidalgo.calvo@est.una.ac.cr'),
(13, 'Jiménez Wang, Kenny Antonio', 'kenny.jimenez.wang@est.una.ac.cr'),
(14, 'Molina Mora, Keynell Josué', 'keynell.molina.mora@est.una.ac.cr'),
(15, 'Naranjo Cerdas, Isaac', 'isaac.naranjo.cerdas@est.una.ac.cr'),
(16, 'Orozco Rayo, Mariela Fernanda', 'mariela.orozco.rayo@est.una.ac.cr'),
(17, 'Ortiz Llanes, Ximena', 'ximena.ortiz.llanes@est.una.ac.cr'),
(18, 'Picado Martínez, Fernando José', 'fernando.picado.martinez@est.una.ac.cr'),
(19, 'Porras Núñez, Paulina', 'paulina.porras.nunez@est.una.ac.cr'),
(20, 'Ramirez Calderón, Sebastián', 'sebastian.ramirez.calderon@est.una.ac.cr'),
(21, 'Retana Segura, Efraín Ignacio', 'efrain.retana.segura@est.una.ac.cr'),
(22, 'Sanchez Mena, Leonardo', 'leonardo.sanchez.mena@est.una.ac.cr'),
(23, 'Solano Valverde, Julissa', 'julissa.solano.valverde@est.una.ac.cr'),
(24, 'Traña Obando, María Alejandra', 'maria.trana.obando@est.una.ac.cr'),
(25, 'Valverde Fallas, Katherine Susana', 'katherine.valverde.fallas@est.una.ac.cr'),
(26, 'Vargas Morales, Jean Jesús', 'jean.vargas@est.una.ac.cr'),
(27, 'Vásquez Solís, Dorian Esteban', 'dorian.vasquez.solis@est.una.ac.cr'),
(28, 'Villarroel Abaduca, Daniel', 'daniel.villarroel.abaduca@est.una.ac.cr'),
(29, 'Zárate Hernández, Nicolás Alfredo', 'nicolas.zarate.hernandez@est.una.ac.cr');

INSERT INTO prestamo (id_prestamo, fecha_prestamo, fecha_devolucion, libro_id_libro, usuario_id_usuario)
VALUES
(1, '2025-10-15', '2025-10-23', 1, 2),
(2, '2025-10-15', '2025-10-23', 1, 2),
(3, '2025-10-15', '2025-10-23', 1, 2),
(4, '2025-10-15', '2025-10-23', 3, 6),
(20, '2025-09-01', '2025-09-09', 1, 2),
(21, '2025-09-01', '2025-09-09', 2, 3),
(28, '2025-09-05', '2025-09-13', 4, 5),
(29, '2025-09-10', '2025-09-18', 1, 7),
(30, '2025-09-15', '2025-09-23', 3, 2);
