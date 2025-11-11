package com.example.chatgpt.service;

import com.example.chatgpt.model.Message;
import com.example.chatgpt.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    private final MessageRepository messageRepository;

    public ChatService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message saveMessage(String sender, String content) {
        Message m = new Message(sender, content, LocalDateTime.now());
        return messageRepository.save(m);
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public String getBotResponse(String userMessage) {
        if (userMessage == null) {
            return "I didn't understand that.";
        }
        String msg = userMessage.toLowerCase();

        if (msg.contains("assalamualaikum")) {
            return "Walaikum Assalam! Welcome my Dear❤️ Nice to meet you. How can I help you?";
        }

        if (msg.contains("hello") || msg.contains("hi")) {
            return "Hey! Welcome my Dear❤️ Nice to meet you. How can I help you?";
        }
        if (msg.contains("how are you")) {
            return "I'm AI. So I don't have feelings but I'm running perfectly!";
        }
        if (msg.contains("name")) {
            return "I'm a ChatBot your AI Assistant❤️";
        }
        if (msg.contains("html")) {
            return "HTML is the structure of a web page.";
        }
        if (msg.contains("css")) {
            return "CSS styles and designs your webpage.";
        }
        if (msg.contains("spring boot")) {
            return "Spring Boot helps you build Java applications quickly.";
        }
        if (msg.contains("mysql")) {
            return "MySQL is a relational database to store your application's data.";
        }
        if (msg.contains("good morning")) {
        return "Good morning! Hope you have a great day ahead.";
    }

    if (msg.contains("good night")) {
        return "Good night! Sleep well and recharge❤️";
    }

    if (msg.contains("thank you") || msg.contains("thanks")) {
        return "You're welcome❤️";
    }

    if (msg.contains("bye") || msg.contains("see you")) {
        return "Goodbye! See you soon❤️";
    }

    if (msg.contains("who created you") || msg.contains("when you born")  || msg.contains("when you build")  || msg.contains("who made by you")) {
        return "I was created by Sumaiya Tosi in 2025. And She is a student of BSc in CSE Engineering at North East University.";
    }

    if (msg.contains("time")) {
        return "I don't have a watch but you can check your system clock.";
    }

    if (msg.contains("date")) {
        return "Today's date is available on your system calendar.";
    }

    if (msg.contains("weather")) {
        return "I cannot fetch live weather but it's always sunny in code land!";
    }

    if (msg.contains("java")) {
        return "Java is a powerful programming language for building applications.";
    }

    if (msg.contains("python")) {
        return "Python is great for beginners and also for AI projects.";
    }

    if (msg.contains("c++")) {
        return "C++ is used for high-performance applications.";
    }

    if (msg.contains("php")) {
        return "PHP is mainly used for web development.";
    }

    if (msg.contains("react")) {
        return "React is a JavaScript library for building UI.";
    }

    if (msg.contains("angular")) {
        return "Angular is a TypeScript-based frontend framework.";
    }

    if (msg.contains("vue")) {
        return "Vue.js is a progressive JavaScript framework for UI.";
    }

    if (msg.contains("nodejs")) {
        return "Node.js allows running JavaScript on the server side.";
    }

    if (msg.contains("spring")) {
        return "Spring framework helps in building enterprise applications.";
    }

    if (msg.contains("hibernate")) {
        return "Hibernate is an ORM tool for Java.";
    }

    if (msg.contains("git")) {
        return "Git is a version control system to track code changes.";
    }

    if (msg.contains("github")) {
        return "GitHub is a platform to host Git repositories.";
    }

    if (msg.contains("docker")) {
        return "Docker helps in containerizing applications.";
    }

    if (msg.contains("kubernetes")) {
        return "Kubernetes orchestrates containerized applications.";
    }

    if (msg.contains("ai")) {
        return "AI stands for Artificial Intelligence.";
    }

    if (msg.contains("ml")) {
        return "ML stands for Machine Learning a subset of AI.";
    }

    if (msg.contains("chatbot")) {
        return "A chatbot is a program that can converse with humans.";
    }

    if (msg.contains("data")) {
        return "Data is the information we process or analyze.";
    }

    if (msg.contains("algorithm")) {
        return "An algorithm is a step-by-step procedure to solve problems.";
    }

    if (msg.contains("programming")) {
        return "Programming is the process of writing code to solve problems.";
    }

    if (msg.contains("computer")) {
        return "A computer executes programs and processes data.";
    }

    if (msg.contains("internet")) {
        return "The Internet connects computers worldwide for communication.";
    }

    if (msg.contains("network")) {
        return "A network connects multiple devices for sharing data.";
    }

    if (msg.contains("server")) {
        return "A server provides services or resources to clients in a network.";
    }
    if (msg.contains("whats up")) {
        return "I'm good❤️ I'm Ready to chat and help you with AI and tech topics.";
    }

    if (msg.contains("what is ai")) {
        return "AI stands for Artificial Intelligence the simulation of human intelligence in machines.";
    }

    if (msg.contains("ai is think")) {
        return "AI mimics human thinking patterns but does not truly 'think' like humans.";
    }

    if (msg.contains("what is agent")) {
        return "In AI an agent is an entity that perceives its environment and takes actions to achieve goals.";
    }

    if (msg.contains("how was you build") || msg.contains("how were you built")) {
        return "I was built using Html, CSS, JavaScript, Spring Boot, MySQL and some predefined logic to respond intelligently.";
    }

    if (msg.contains("what is ai algorithm")) {
        return "AI algorithms are step-by-step computational procedures used to solve problems and make decisions.";
    }

    if (msg.contains("what is ai game algorithm")) {
        return "AI game algorithms are designed to make game characters behave intelligently. e.g. Min-Max Algorithm and Alpha-Beta Pruning.";
    }

    if (msg.contains("ai game examples")) {
        return "Examples of AI in games include Chess, Tic Tac Toe, NPC behavior in RPGs and pathfinding in strategy games.";
    }
    if (msg.contains("difference between ai, ml and dl")) {
        return "AI (Artificial Intelligence) is the technology that enables machines to think and act like humans.\n" + 
                        "ML (Machine Learning) is a subset of AI where machines learn from data and make decisions without being explicitly programmed.\n" + 
                        "DL (Deep Learning) is an advanced form of ML that uses neural networks to analyze large amounts of data and recognize complex patterns such as in images, speech or text.";
    }
    if (msg.contains("examples between ai, ml and dl")) {
        return "Here the examples between AI, ML and DL are AI : Chatbots." + "ML : Spam email detection" + "DL : Face recognition in photos";
    }
     return "I'm not sure about this. Try asking something else!";
 }
}
