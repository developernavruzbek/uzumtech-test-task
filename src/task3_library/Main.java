package task3_library;

import task3_library.service.LibraryService;

public class Main {
    public static void main(String[] args) {
        LibraryService  libraryService = new LibraryService();
        libraryService.serviceMenu();
    }
}
