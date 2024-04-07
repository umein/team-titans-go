-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Mar 22, 2024 at 02:38 PM
-- Server version: 8.2.0
-- PHP Version: 8.2.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `adal`
--

-- --------------------------------------------------------

--
-- Table structure for table `attempt`
--

DROP TABLE IF EXISTS `attempt`;
CREATE TABLE IF NOT EXISTS `attempt` (
  `attemptID` varchar(10) NOT NULL,
  `userID` varchar(10) NOT NULL,
  `lessonID` varchar(10) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `dateTaken` varchar(45) NOT NULL,
  `score` int NOT NULL,
  PRIMARY KEY (`attemptID`),
  KEY `fk_userID` (`userID`),
  KEY `fk_lessonID` (`lessonID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `attempt`
--

INSERT INTO `attempt` (`attemptID`, `userID`, `lessonID`, `dateTaken`, `score`) VALUES
('DT101', '1234', 'HTCD01', 'January 20, 2024', 1),
('DT102', '5678', 'HTCD01', 'December 10, 2023', 2),
('DT103', '5687', 'HTCD01', 'December 30, 2023', 2),
('DT104', '1212', 'HTCD01', 'March 15, 2024', 6),
('DT111', '1234', 'HTCD01', 'January 21, 2024', 3),
('DT113', '5687', 'HTCD01', 'January 5, 2024', 3),
('DT121', '1234', 'HTCD01', 'January 22, 2024', 5),
('DT202', '5678', 'HTTD02', 'December 12, 2023', 3),
('DT203', '5687', 'HTTD02', 'January 8, 2024', 8),
('DT212', '5678', 'HTTD02', 'December 15, 2023', 8),
('DT307', '5687', 'HTRD03', 'January 14, 2024', 7),
('HJM101', '110', 'JMMC01', 'January 31, 2024', 5),
('HJM102', '5688', 'JMMC01', 'December 20, 2023', 2),
('HJM103', '1385', 'JMMC01', 'December 28, 2023', 3),
('HJM112', '5688', 'JMMC01', 'December 21, 2023', 8),
('HJM113', '1385', 'JMMC01', 'December 28, 2023', 8),
('HJM201', '110', 'JJNCR02', 'February 10, 2024', 3),
('HJM202', '5688', 'JJNCR02', 'December 22, 2023', 8),
('HJM203', '1385', 'JJNCR02', 'December 30, 2023', 5),
('HJM204', '3548', 'JMMC01', 'January 08, 2024', 7),
('HJM211', '110', 'JJNCR02', 'February 12, 2024', 4),
('HJM214', '3548', 'JJNCR02', 'January 14, 2024', 6),
('HJM301 ', '110', 'BJUYCP03', 'February 12, 2024', 1),
('HJM302', '5688', 'BJUYCP03', 'December 22, 2023', 7),
('HJM311', '110', 'BJUYCP03', 'February 13, 2024', 2),
('HJM321', '110', 'BJUYCP03', 'February 15, 2024', 3),
('HJM331', '110', 'BJUYCP03', 'February 16, 2024', 8),
('MM101', '2222', 'MMLD01', 'March 22, 2024', 2),
('MM102', '3333', 'MMLD01', 'February 01, 2024', 8),
('MM111', '2222', 'MMLD01', 'March 23, 2024', 3),
('MM121', '2222', 'MMLD01', 'March 24, 2024', 4),
('MM202', '3333', 'EUSFM02', 'February 05, 2024', 8),
('MM302', '3333', 'SSELM03', 'February 06, 2024', 2),
('MM312', '3333', 'SSELM03', 'February 09, 2024', 8);

-- --------------------------------------------------------

--
-- Table structure for table `certificates`
--

DROP TABLE IF EXISTS `certificates`;
CREATE TABLE IF NOT EXISTS `certificates` (
  `certificateID` varchar(10) NOT NULL,
  `progressID` varchar(10) NOT NULL,
  `dateGiven` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`certificateID`),
  UNIQUE KEY `progressID` (`progressID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `certificates`
--

INSERT INTO `certificates` (`certificateID`, `progressID`, `dateGiven`) VALUES
('CDT01', 'PDT01', 'March 20, 2024'),
('CDT02', 'PDT02', NULL),
('CDT03', 'PDT03', ''),
('CDT04', 'PDT04', 'January 14, 2024'),
('CDT05', 'PDT05', NULL),
('CHJM01', 'PHJM01', 'February 16, 2024'),
('CHJM02', 'PHJM02', NULL),
('CHJM03', 'PHJM03', NULL),
('CHJM04', 'PHJM04', 'December 22, 2023'),
('CMM01', 'PMM01', NULL),
('CMM02', 'PMM02', ''),
('CMM03', 'PMM03', 'February 09, 2024'),
('CMM04', 'PMM04', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `progress`
--

DROP TABLE IF EXISTS `progress`;
CREATE TABLE IF NOT EXISTS `progress` (
  `progressID` varchar(10) NOT NULL,
  `userID` varchar(10) NOT NULL,
  `topicID` varchar(10) NOT NULL,
  `progressPercentage` int NOT NULL,
  PRIMARY KEY (`progressID`),
  KEY `fk_topicID` (`topicID`),
  KEY `fk_progUserID` (`userID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `progress`
--

INSERT INTO `progress` (`progressID`, `userID`, `topicID`, `progressPercentage`) VALUES
('PDT01', '1212', 'DT', 33),
('PDT02', '1234', 'DT', 33),
('PDT03', '5678', 'DT', 67),
('PDT04', '5687', 'DT', 100),
('PDT05', '1212', 'DT', 33),
('PHJM01', '110', 'HJM', 100),
('PHJM02', '1385', 'HJM', 67),
('PHJM03', '3548', 'HJM', 67),
('PHJM04', '5688', 'HJM', 100),
('PMM01', '1111', 'MM', 33),
('PMM02', '2222', 'MM', 33),
('PMM03', '3333', 'MM', 100),
('PMM04', '5678', 'MM', 0);

-- --------------------------------------------------------

--
-- Table structure for table `question`
--

DROP TABLE IF EXISTS `question`;
CREATE TABLE IF NOT EXISTS `question` (
  `questionID` varchar(10) NOT NULL,
  `lessonID` varchar(10) CHARACTER SET latin1 COLLATE latin1_swedish_ci NOT NULL,
  `question` text NOT NULL,
  `option1` text NOT NULL,
  `option2` text NOT NULL,
  `option3` text NOT NULL,
  `option4` text NOT NULL,
  `correctAnswer` text NOT NULL,
  PRIMARY KEY (`questionID`),
  KEY `fk_quesLessonID` (`lessonID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `question`
--

INSERT INTO `question` (`questionID`, `lessonID`, `question`, `option1`, `option2`, `option3`, `option4`, `correctAnswer`) VALUES
('ATDT01', 'HTTD02', 'What are the four primary elements associated with dragon taming?', 'Fire, water, earth, wind', 'Metal, wood, water, fire', 'Air, fire, earth ice', ' Lightning, darkness, light, ice', 'Fire, water, earth, wind'),
('ATDT02', 'HTTD02', 'How can you harmonize with a dragon of fire affinity?', 'By dousing it with water', 'By fueling its flames', 'By cooling it down with ice', 'By understanding its fiery temperament', 'By understanding its fiery temperament'),
('ATDT03', 'HTTD02', 'Which element is typically associated with dragons that dwell in watery habitats?', 'Fire', 'Water', 'Earth', 'Air', 'Water'),
('ATDT04', 'HTTD02', 'What is essential for mastering elemental control in dragon taming?', 'Understanding the seasons', ' Understanding dragon anatomy', 'Understanding the properties of each element', 'Understanding dragon psychology', 'Understanding the properties of each element'),
('ATDT05', 'HTTD02', 'Which elemental affinity might a dragon with wings adapted for swift flight possess?', 'Fire', 'Water', 'Air', 'Earth', 'Air'),
('ATDT06', 'HTTD02', 'How might you demonstrate mastery over the earth element to a dragon?', 'By creating earthquakes', ' By manipulating plants and vegetation', ' By igniting fires', 'By controlling the weather', ' By manipulating plants and vegetation'),
('ATDT07', 'HTTD02', 'What is the significance of understanding elemental affinities in dragon taming?', 'It helps you predict the future', 'It allows you to control the elements themselves', ' It helps you bond with and command dragons of different types', 'It gives you power over nature', ' It helps you bond with and command dragons of different types'),
('ATDT08', 'HTTD02', 'Which element might a dragon with scales adapted to withstand extreme heat possess?', 'Fire', 'Water', 'Air', 'Earth', 'Fire'),
('ELM01', 'SSELM03', 'What is the main objective of \"Sirens of the Sea: Exploring the Lore of Mermaids\"?', 'Studying oceanography', 'Capturing mermaids for research', ' Exploring the lore and mythology of mermaids', 'Investigating modern maritime technology   ', ' Exploring the lore and mythology of mermaids'),
('ELM02', 'SSELM03', ' What does each discovery in this journey unveil?', 'Scientific facts about marine life', 'Captivating stories and cultural significance of mermaids', 'Techniques for deep-sea diving', ' Strategies for fishing   ', 'Captivating stories and cultural significance of mermaids'),
('ELM03', 'SSELM03', 'What does the tapestry of enchantment mentioned in the description do?', 'Fosters fear of the ocean', 'Suppresses imagination', 'Captivates imaginations through the ages', 'Encourages disbelief in myths   ', 'Captivates imaginations through the ages'),
('ELM04', 'SSELM03', 'What is the nature of the journey described?', ' Tedious and uninteresting', 'Mesmerizing and enchanting', ' Dangerous and risky', ' Focused on scientific research', 'Mesmerizing and enchanting'),
('ELM05', 'SSELM03', 'What is emphasized about mermaids in this exploration?', 'Their physical appearance', 'Their habitat preferences', 'Their captivating stories and cultural significance', ' Their diet', 'Their captivating stories and cultural significance'),
('ELM06', 'SSELM03', 'What effect does the exploration of mermaid lore have?', 'Decreases interest in mythology', 'Increases disbelief in folklore', 'Weaves a tapestry of enchantment echoing through ages', 'Promotes fear of the sea', 'Weaves a tapestry of enchantment echoing through ages'),
('ELM07', 'SSELM03', 'What promise is made by \"Sirens of the Sea: Exploring the Lore of Mermaids\"?', ' To uncover the mysteries of the Bermuda Triangle', 'To reveal scientific truths about marine life', 'To explore captivating stories and cultural significance of mermaids', 'To study modern maritime transportation', 'To explore captivating stories and cultural significance of mermaids'),
('ELM08', 'SSELM03', ' How does the journey engage participants?', 'Through technical lectures on maritime technology', 'Through captivating exploration of mermaid lore', 'Through dry scientific analysis of marine ecosystems', ' Through discussions on fishing techniques', 'Through captivating exploration of mermaid lore'),
('FNM01', 'HTRD03', 'What is an essential skill for mastering flight and navigation with dragons?', 'Swimming', 'Running ', 'Map Reading', 'Climbing Trees', 'Map Reading'),
('FNM02', 'HTRD03', 'How can understanding aerodynamics benefit dragon taming?', 'It helps predict earthquakes', ' It enables safer and more efficient flight', 'It allows control over the weather', 'It improves hunting skills', ' It enables safer and more efficient flight'),
('FNM03', 'HTRD03', 'What is celestial navigation?', 'Navigating by the stars and other celestial bodies', 'Navigating underground caves', 'Navigating through forests', 'Navigating underwater', 'Navigating by the stars and other celestial bodies'),
('FNM04', 'HTRD03', 'Why is mastering navigation important in dragon taming?', 'To avoid getting lost', 'To impress other dragon tamers', 'To control the dragon\'s movements', ' To explore new territories safely', ' To explore new territories safely'),
('FNM05', 'HTRD03', 'Which of the following is NOT a common method of navigation used in dragon taming?', 'Using a compass', 'Following landmarks', 'Observing the phases of the moon', 'Using echolocation', 'Using echolocation'),
('FNM06', 'HTRD03', 'How can you ensure a smooth flight with your dragon companion?', 'By avoiding high altitudes', ' By maintaining good communication and trust', ' By flying solo without guidance', 'By wearing heavy armor', ' By maintaining good communication and trust'),
('FNM07', 'HTRD03', 'What role does understanding wind patterns play in dragon taming?', 'It allows for faster flight', 'It helps predict weather changes', ' It attracts other dragons', 'It prevents aerial collisions', 'It helps predict weather changes'),
('FNM08', 'HTRD03', 'What is the significance of flight and navigation mastery in dragon taming?', ' It enables efficient transportation', ' It allows exploration of distant lands', 'It strengthens the bond between dragon and tamer', ' All of the above', ' All of the above'),
('JJJ01', 'JJNCR02', 'In one of the lessons, learners delve into advanced data structures. Which data structure is commonly covered in this context?', ' Binary trees', 'Linear arrays', ' Single-linked lists', 'Stacks', 'Binary trees'),
('JJJ02', 'JJNCR02', ' In the lesson on algorithm optimization, what technique is often discussed to improve the efficiency of algorithms?', ' Recursion', 'Bubble sort', 'Dynamic programming', 'Linear search', 'Dynamic programming'),
('JJJ03', 'JJNCR02', 'Which aspect of Java programming is typically emphasized in the lesson on exception handling?', ' Preventing exceptions from occurring', 'Ignoring exceptions and continuing program execution', 'Properly handling unexpected errors during runtime', 'Avoiding try-catch blocks for simplicity', 'Properly handling unexpected errors during runtime'),
('JJJ04', 'JJNCR02', ' In the lesson on multi-threading, what concept is often discussed regarding concurrent execution of tasks?', 'Inheritance', 'Synchronization', 'Abstraction', 'Polymorphism', 'Synchronization'),
('JJJ05', 'JJNCR02', ' Which Java framework is commonly introduced in the lesson on web development?', ' Spring Framework', 'Hibernate', ' JavaFX', ' JUnit', ' Spring Framework'),
('JJJ06', 'JJNCR02', ' In the lesson on GUI (Graphical User Interface) development, what library is frequently utilized for creating user interfaces in Java?', ' Swing', 'JAVAFX', 'AWT', 'SWT', 'JAVAFX'),
('JJJ07', 'JJNCR02', 'Which aspect of Java programming is typically covered in the lesson on file I/O (Input/Output)?', ' Interacting with databases', 'Handling user input from the console', 'Reading from and writing to files', 'Parsing JSON data', 'Reading from and writing to files'),
('JJJ08', 'JJNCR02', 'In the lesson on network programming, what API is commonly utilized for creating networked applications in Java?', ' Java RMI (Remote Method Invocation)', 'JDBC (Java Database Connectivity)', 'JAX-RS (Java API for RESTful Web Services)', ' Socket API', ' Socket API'),
('MC01', 'JMMC01', 'In the first lesson of \"Java Man: Mastering the Code,\" what fundamental concept of Java programming is typically introduced?', 'Inheritance', 'Polymorphism', 'Object instantiation', 'Exception handling', 'Object instantiation'),
('MC02', 'JMMC01', ' What key aspect of Java syntax is commonly covered in the second lesson of \"Java Man\"?', 'Conditional statements (if-else)', 'Loops (for, while)', 'Data types and variables', 'Method declarations and invocations', 'Loops (for, while)'),
('MC03', 'JMMC01', ' Which topic is typically emphasized in the third lesson of \"Java Man\" regarding Java programming principles?', 'Encapsulation', 'Abstraction', 'Modularity', 'Encapsulation', 'Encapsulation'),
('MC04', 'JMMC01', 'In the lesson on exception handling, what concept is often discussed to manage unexpected errors in Java programs?', 'try-catch blocks', ' if-else statements', 'switch-case statements', 'loops', 'try-catch blocks'),
('MC05', 'JMMC01', 'What fundamental concept of object-oriented programming (OOP) is typically introduced in the lesson on inheritance?', ' Polymorphism', ' Encapsulation', ' Abstraction', 'Subclassing and superclassing', 'Subclassing and superclassing'),
('MC06', 'JMMC01', 'In the lesson on collections and data structures, which Java class is often discussed for implementing dynamic arrays?', ' ArrayList', 'LinkedList', 'HashMap', 'HashSet', 'ArrayList'),
('MC07', 'JMMC01', ' Which topic is commonly covered in the lesson on file I/O (Input/Output) operations in Java?', ' Writing SQL queries', 'Parsing XML data', 'Reading from and writing to text files', ' Using JavaFX for GUI development', 'Reading from and writing to text files'),
('MC08', 'JMMC01', 'In the final lesson of \"Java Man: Mastering the Code,\" what concept is often emphasised to reinforce Java mastery?', 'Debugging techniques', 'Advanced data structures', 'Best practices in coding conventions', 'Collaboration with peers', 'Best practices in coding conventions'),
('MM01', 'MMLD01', 'What is the primary focus of \"Mermaid Mythos: Legends of the Deep\"?', 'Exploring oceanic ecosystems', ' Uncovering legends and mysteries about mermaids', 'Studying marine biology', 'Learning about underwater civilizations', ' Uncovering legends and mysteries about mermaids'),
('MM02', 'MMLD01', 'What is the main theme of the tales presented in \"Mermaid Mythos: Legends of the Deep\"?', ' Adventure on the high seas', ' Exploration of marine life', 'The enduring fascination with mermaids', ' Solving underwater mysteries', 'The enduring fascination with mermaids'),
('MM03', 'MMLD01', 'How does \"Mermaid Mythos: Legends of the Deep\" immerse its audience?', 'By teaching scuba diving techniques', 'Through tales that transport them to the ocean depths', ' By providing scientific facts about marine life', 'Through virtual reality experiences', 'Through tales that transport them to the ocean depths'),
('MM04', 'MMLD01', ' What is the ultimate goal of experiencing \"Mermaid Mythos: Legends of the Deep\"?', 'To become a mermaid', 'To uncover timeless legends and mysteries', 'To study underwater archaeology', 'To train as a marine biologist', 'To uncover timeless legends and mysteries'),
('MM05', 'MMLD01', ' What aspect of mermaids is emphasized in \"Mermaid Mythos: Legends of the Deep\"?', 'Their diet and habitat', 'Their cultural significance and mythical nature', ' Their interaction with marine creatures', 'Their role in modern maritime navigation', 'Their cultural significance and mythical nature'),
('MM06', 'MMLD01', 'How are the tales in \"Mermaid Mythos: Legends of the Deep\" described?', 'Boring and uninteresting', 'Engaging and enchanting', 'Factual and scientific', 'Unrealistic and fantastical', 'Factual and scientific'),
('MM07', 'MMLD01', 'What does \"Mermaid Mythos: Legends of the Deep\" promise to unveil?', ' The mysteries of space exploration', 'The secrets of oceanic currents', 'The captivating stories surrounding mermaids', 'The history of deep-sea exploration', 'The captivating stories surrounding mermaids'),
('MM08', 'MMLD01', ' What type of experience does \"Mermaid Mythos: Legends of the Deep\" offer?', ' A virtual reality game', 'A documentary series', 'An interactive storytelling journey', 'A marine biology course', 'A documentary series'),
('TDLH01', 'HTCD01', 'First step in dragon training?', 'Observation', 'Riding', 'Naming', 'Feeding', 'Observation'),
('TDLH02', 'HTCD01', 'How to bond with our dragon?', 'Play with it', 'Make it do errands', 'Respect it', 'Leave it alone', 'Respect it'),
('TDLH03', 'HTCD01', 'What does the dragon feels when it has its pulled back and raised hackles?', 'Happy', 'Wary', 'Angry', 'Loving', 'Angry'),
('TDLH04', 'HTCD01', 'A healthy diet for dragon except:', 'Cow', 'Fish', 'Humans', 'Sheep', 'Cow'),
('TDLH05', 'HTCD01', 'Which tool is recommended for dragon grooming in the tutorial?', 'Brush of Tranquility', 'Grooming Glove', 'Scale Scraper', 'Dragon Treats', 'Grooming Glove'),
('TDLH06', 'HTCD01', 'According to the tutorial, what is the recommended duration for a dragon training sesion?', '15 minutes', '30 minutes', '1 hour', '2 hours', '30 minutes'),
('TDLH07', 'HTCD01', 'What is a sleek, black dragons known for their incredible speed, agility, and intelligence?', 'Night Fury', 'Monstrous Nightmare', 'Deadly Nodder', 'Gronckles', 'Night Fury'),
('TDLH08', 'HTCD01', 'Key to a strong bond training?', 'Offering treats', 'Spending Time', 'Using a firm hand ', 'Keeping a distance', 'Spending Time'),
('TFM01', 'EUSFM02', 'What is the main focus of \"Enchantment Under the Sea: The Fascination of Mermaids\"?', 'Exploration of outer space', 'Understanding ocean currents', 'Capturing mermaids', 'Exploring the allure of mermaids', 'Exploring the allure of mermaids'),
('TFM02', 'EUSFM02', 'How does the exploration in \"Enchantment Under the Sea: The Fascination of Mermaids\" affect humanity?', 'Decreases interest in marine life', 'Sparks imagination and inspires dreams', 'Increases fear of the ocean', 'Results in scientific discoveries', 'Sparks imagination and inspires dreams'),
('TFM03', 'EUSFM02', 'What is the long-lasting effect mentioned in the description?', 'Decreased interest in fantasy', 'Increased fear of mermaids', 'Captivated imaginations for centuries', 'Shifted focus to outer space exploration', 'Captivated imaginations for centuries'),
('TFM04', 'EUSFM02', 'What is the ultimate goal of \"Enchantment Under the Sea: The Fascination of Mermaids\"?', 'To capture mermaids for research', 'To uncover scientific facts about marine life', 'To explore underwater caves', 'To delve into the fascination surrounding mermaids', 'To delve into the fascination surrounding mermaids'),
('TFM05', 'EUSFM02', ' How are mermaids depicted in this exploration?', 'As ordinary sea creatures', ' As mystical and captivating beings', 'As fearsome predators', 'As creatures to be avoided', ' As mystical and captivating beings'),
('TFM06', 'EUSFM02', 'What is mentioned as a result of the allure of mermaids?', 'Decreased interest in the ocean', ' Increased exploration of outer space', ' Sparked imaginations and inspired dreams', 'Reduced creativity among humans', ' Sparked imaginations and inspired dreams'),
('TFM07', 'EUSFM02', 'What promise does \"Enchantment Under the Sea: The Fascination of Mermaids\" make?', 'To uncover the mysteries of ocean depths', ' To reveal the secrets of ancient civilizations', 'To explore the fascination and wonder surrounding mermaids', 'To provide scientific analysis of oceanic ecosystems', 'To explore the fascination and wonder surrounding mermaids'),
('TFM08', 'EUSFM02', 'How does \"Enchantment Under the Sea: The Fascination of Mermaids\" engage its audience?', 'Through dry scientific lectures', 'Through captivating storytelling and exploration', ' Through virtual reality experiences', ' Through virtual reality experiences', 'Through captivating storytelling and exploration'),
('UYCP01', 'BJUYCP03', 'In the lesson on object-oriented programming (OOP), what design pattern is commonly discussed to promote loose coupling and high cohesion among classes?', 'Singleton', 'Factory Method', 'Observer', 'Dependency Injection', 'Dependency Injection'),
('UYCP02', 'BJUYCP03', 'What advanced topic is typically covered in the lesson on functional programming with Java?', 'Currying', 'Lazy evaluation', 'Memorization', 'Monads', 'Monads'),
('UYCP03', 'BJUYCP03', 'In the lesson on control flow statements, what concept related to concurrency and parallelism might be introduced to learners?', 'Thread synchronization', 'Reactive programming', 'Asynchronous I/O', ' MapReduce', 'Thread synchronization'),
('UYCP04', 'BJUYCP03', ' Which advanced technique is often discussed in the lesson on methods and functions to enable functional programming paradigms in Java?', 'Higher-order functions', ' Method references', 'Static imports', 'Covariant return types', 'Higher-order functions'),
('UYCP05', 'BJUYCP03', 'In the lesson on exception handling, what design pattern might be introduced to handle exceptions more gracefully?', 'Chain of Responsibility', 'Strategy', 'Command', 'Decorator', 'Chain of Responsibility'),
('UYCP06', 'BJUYCP03', 'Which advanced data structure is commonly introduced in the lesson on collections and data structures for efficient range queries?', 'Skip List', 'B-tree', 'Trie', 'Segment Tree', 'Segment Tree'),
('UYCP07', 'BJUYCP03', 'What advanced I/O mechanism might be discussed in the lesson on file I/O operations to enhance performance when dealing with large files?', ' Buffered I/O', 'Memory-mapped files', 'NIO (New I/O) APIs', 'File Locking', 'NIO (New I/O) APIs'),
('UYCP08', 'BJUYCP03', 'In the final lesson, what advanced software engineering practice might be emphasized to ensure code maintainability and scalability?', 'Aspect-oriented programming (AOP)', 'Continuous integration and deployment (CI/CD)', 'Domain-driven design (DDD)', ' Behavior-driven development (BDD)', 'Continuous integration and deployment (CI/CD)');

-- --------------------------------------------------------

--
-- Table structure for table `topic`
--

DROP TABLE IF EXISTS `topic`;
CREATE TABLE IF NOT EXISTS `topic` (
  `topicID` varchar(10) NOT NULL,
  `topicTitle` text NOT NULL,
  `topicDescription` text NOT NULL,
  `topicNumber` int NOT NULL,
  PRIMARY KEY (`topicID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `topic`
--

INSERT INTO `topic` (`topicID`, `topicTitle`, `topicDescription`, `topicNumber`) VALUES
('DT', 'Dragon Taming', 'Dragon Taming imparts essential skills for understanding and managing dragons, covering behavior, trust building, and practical techniques. Ideal for fantasy enthusiast and aspiring dragon handlers.', 1),
('HJM', 'How to be a Java Man', 'Embark in a transformative journey into the world of Java, where every line of code is a step towards becoming a digital virtuoso, equipped with the skills and knowledge to navigate the complexities of software development, unleash innovation, and carve your path to success in the ever-evolving landscape of technology. ', 2),
('MM', 'Mermaids', 'Dive into the mysterious depth of the ocean as you uncover the secrets of mermaids. This topic explores the lore, characteristics, and the mythical allure of mermaids, making it a captivating journey for those fascinated by aquatic wonders and folklore.', 3);

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
CREATE TABLE IF NOT EXISTS `user` (
  `userID` varchar(10) NOT NULL,
  `userName` varchar(20) NOT NULL,
  `email` varchar(50) NOT NULL,
  `lastName` varchar(20) NOT NULL,
  `firstName` varchar(20) NOT NULL,
  `password` varchar(20) NOT NULL,
  `userType` varchar(10) NOT NULL,
  `contactNumber` int NOT NULL,
  PRIMARY KEY (`userID`),
  UNIQUE KEY `userName` (`userName`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`userID`, `userName`, `email`, `lastName`, `firstName`, `password`, `userType`, `contactNumber`) VALUES
('110', 'Fish', 'aquaman@gmail.com', 'Munar', 'Carlo', 'yuni4eva', 'Learner', 214856875),
('1111', 'Blair', 'blairWitch@gmail.com', 'Munar', 'Emily', 'a54rfa3', 'Learner', 214545454),
('1212', 'Edeline', 'edie@gmail.com', 'Munar', 'Eunice', 'fd45gt7', 'Learner', 214666666),
('1234', 'Toothless', 'hiccup@gmail.com', 'Alvarez', 'Alexandra', 'mmnjkl9', 'Learner', 21478973),
('1385', 'Ken', '4barbie@gmail.com', 'Lumanglas', 'Yenzy', 'hakdog2', 'Learner', 214422872),
('2222', 'Ironman', 'starkindustries@gmail.com', 'Stark', 'Tony', 'sdaf324', 'Learner', 214656588),
('3333', 'Spiderman', 'mj@gmail.com', 'Parker', 'Peter', 'sdad324', 'Learner', 214457112),
('3454', 'Fallon', 'princessFallon@gmail.com', 'Carter', 'Adrienne', '59523232', 'Learner', 214665989),
('3548', 'Barbie', '4ken@gmail.com', 'Sotelo', 'Empot', 'asdfghjkl', 'Learner', 214588555),
('5678', 'Stormfly', 'butter@gmail.com', 'Fillet', 'Magnon', 'dune2113', 'Learner', 214652354),
('5687', 'Ashlyn', 'ashi@gmail.com', 'Oliver', 'Nicole', '12121221', 'Learner', 214598595),
('5688', 'Genevieve', 'jinifer@gmail.com', 'Ihnashal', 'Siken', 'spicy33', 'Learner', 214656565),
('7777', 'Superman', 'krypotonite@gmail.com', 'Kent', 'Clark', 'sdauf032', 'Learner', 214598888);

-- --------------------------------------------------------

--
-- Table structure for table `videolesson`
--

DROP TABLE IF EXISTS `videolesson`;
CREATE TABLE IF NOT EXISTS `videolesson` (
  `lessonID` varchar(10) NOT NULL,
  `topicID` varchar(10) NOT NULL,
  `videoLink` text NOT NULL,
  `lessonTitle` varchar(100) NOT NULL,
  `lessonDescription` text NOT NULL,
  `lessonNumber` int NOT NULL,
  `maxScore` int NOT NULL,
  `passingScore` int NOT NULL,
  PRIMARY KEY (`lessonID`),
  UNIQUE KEY `lessonTitle` (`lessonTitle`),
  KEY `fk_vidTopicID` (`topicID`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `videolesson`
--

INSERT INTO `videolesson` (`lessonID`, `topicID`, `videoLink`, `lessonTitle`, `lessonDescription`, `lessonNumber`, `maxScore`, `passingScore`) VALUES
('BJUYCP03', 'HJM', 'https://www.BJUYCP03.com/', 'Becoming Java: Unleashing Your Coding Potential', 'Unleash your coding potential and embark on a journey of self-discovery and growth with Java as your companion, where each step taken brings you closer to realizing your full coding prowess and unleashing your creativity in the digital world.', 3, 8, 4),
('EUSFM02', 'MM', 'https://www.EUSFM02.com/', 'Enchantment Under the Sea: The Fascination of Mermaids', 'Dive into the captivating allure of mermaids, where each exploration reveals the fascination and wonder that has captivated humanity for centuries, sparking imaginations and inspiring dreams of underwater realms.', 2, 8, 4),
('HTCD01', 'DT', 'https://www.HTCD01.com/', 'How to Choose your Dragons', 'Explore dragon species and considerations for choosing your ideal companion.', 1, 8, 4),
('HTRD03', 'DT', 'https://www.HTRD03.com/', 'How to Ride your Dragons', 'Master the art of dragn riding from takeoff to landing in this thrilling video.', 3, 8, 4),
('HTTD02', 'DT', 'https://www.HTTD02.com/', 'How to Train your Dragons', 'Learn Dragon training essentials, from behavior understanding to advance techniques.', 2, 8, 4),
('JJNCR02', 'HJM', 'https://www.JJNCR02.com/', ' Java Journeys: Navigating the Coding Realm', 'Navigate the vast landscape of coding with Java as your guide, where each journey leads you through the intricacies of the coding realm, offering insights and techniques to navigate challenges and unlock new possibilities.', 2, 8, 4),
('JMMC01', 'HJM', 'https://www.JMMC01.com/', 'Java Man: Mastering the Code', 'Embark on a transformative journey to become a Java master, where each lesson unlocks the secrets of coding mastery, empowering you to wield the power of Java with confidence and expertise.', 1, 8, 4),
('MMLD01', 'MM', 'https://www.MMLD01.com/', 'Mermaid Mythos: Legends of the Deep', 'Immerse yourself in the enchanting world of mermaids, where each tale transports you to the depths of the ocean to uncover the timeless legends and mysteries surrounding these mythical creatures.', 1, 8, 4),
('SSELM03', 'MM', 'https://www.SSELM03.com/', 'Sirens of the Sea: Exploring the Lore of Mermaids', ' Embark on a mesmerizing journey to explore the lore and mythology of mermaids, where each discovery unveils the captivating stories and cultural significance of these ethereal beings, weaving a tapestry of enchantment that echoes through the ages.', 3, 8, 4);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `attempt`
--
ALTER TABLE `attempt`
  ADD CONSTRAINT `fk_assessmentID` FOREIGN KEY (`lessonID`) REFERENCES `videolesson` (`lessonID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_userID` FOREIGN KEY (`userID`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `certificates`
--
ALTER TABLE `certificates`
  ADD CONSTRAINT `fk_progressID` FOREIGN KEY (`progressID`) REFERENCES `progress` (`progressID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `progress`
--
ALTER TABLE `progress`
  ADD CONSTRAINT `fk_progUserID` FOREIGN KEY (`userID`) REFERENCES `user` (`userID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_topicID` FOREIGN KEY (`topicID`) REFERENCES `topic` (`topicID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `question`
--
ALTER TABLE `question`
  ADD CONSTRAINT `fk_quesLessonID` FOREIGN KEY (`lessonID`) REFERENCES `videolesson` (`lessonID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `videolesson`
--
ALTER TABLE `videolesson`
  ADD CONSTRAINT `fk_vidTopicID` FOREIGN KEY (`topicID`) REFERENCES `topic` (`topicID`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
