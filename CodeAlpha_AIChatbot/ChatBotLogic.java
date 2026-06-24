public class ChatBotLogic {

    public static String getResponse(String input) {

        input = input.toLowerCase();

        if(input.contains("hello")
                || input.contains("hi")
                || input.contains("hey")
                || input.contains("hlw")) {

            return "Hello! Nice to meet you.";
        }

        if(input.contains("java")) {
            return "Java is a powerful object-oriented programming language.";
        }

        if(input.contains("ai")) {
            return "Artificial Intelligence enables machines to simulate human intelligence.";
        }

        if(input.contains("internship")) {
            return "CodeAlpha provides internships in multiple technology domains.";
        }

        if(input.contains("sad")) {
            return "Don't worry. Better days are coming.";
        }

        if(input.contains("happy")) {
            return "That's wonderful to hear!";
        }

        if(input.contains("bye")) {
            return "Goodbye! Have a great day.";
        }

        return "I am still learning. Please ask another question.";
    }
}