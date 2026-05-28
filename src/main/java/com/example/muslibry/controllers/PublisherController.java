package com.example.muslibry.controllers;

import com.example.muslibry.commands.PublisherCommand;
import com.example.muslibry.converters.PublisherCommandToPublisher;
import com.example.muslibry.converters.PublisherToPublisherCommand;
import com.example.muslibry.model.Publisher;
import com.example.muslibry.repositories.PublisherRepositories;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Optional;

@Controller
public class PublisherController {

    private final PublisherRepositories publisherRepositories;
    private final PublisherCommandToPublisher publisherCommandToPublisher;
    private final PublisherToPublisherCommand publisherToPublisherCommand;

    public PublisherController(PublisherRepositories publisherRepositories,
                               PublisherCommandToPublisher publisherCommandToPublisher,
                               PublisherToPublisherCommand publisherToPublisherCommand) {
        this.publisherRepositories = publisherRepositories;
        this.publisherCommandToPublisher = publisherCommandToPublisher;
        this.publisherToPublisherCommand = publisherToPublisherCommand;
    }

    @RequestMapping(value= {"/publisher", "publisher/list"})
    public String getPublisher(Model model) {

        model.addAttribute("publisher", publisherRepositories.findAll());
        return "publisher/list";
    }

    @GetMapping("/publisher/new")
    public String newPublisher(Model model) {

        model.addAttribute("publisher", new PublisherCommand());
        return "publisher/addedit";
    }

    @PostMapping("/publisher")
    public String saveOrUpdate(@ModelAttribute PublisherCommand command) {

        Publisher detachedPublisher = publisherCommandToPublisher.convert(command);
        Publisher savedPublisher = publisherRepositories.save(detachedPublisher);
        return "redirect:/publisher/" + savedPublisher.getId() + "/show";
    }

    @RequestMapping("/publisher/{id}/edit")
    public String editPublisher(Model model, @PathVariable("id") Long id) {

        Optional<Publisher> publisherOpt = publisherRepositories.findById(id);
        if (publisherOpt.isPresent()) {
            PublisherCommand command = publisherToPublisherCommand.convert(publisherOpt.get());
            model.addAttribute("publisher", command);
            return "publisher/addedit";
        } else {
            return "redirect:/publisher";
        }
    }

    @RequestMapping("/publisher/{id}/show")
    public String getPublisherDetails(Model model, @PathVariable("id") Long id) {

        Optional<Publisher> publisherOpt = publisherRepositories.findById(id);
        if (publisherOpt.isPresent()) {
            PublisherCommand command = publisherToPublisherCommand.convert(publisherOpt.get());
            model.addAttribute("publisher", command);
            return "publisher/show";
        } else {
            return "redirect:/publisher";
        }
    }

    @RequestMapping("/publisher/{id}/delete")
    public String deletePublisher(@PathVariable("id") Long id) {

        publisherRepositories.deleteById(id);
        return "redirect:/publisher";
    }
}
