package org.example;

import org.apache.jena.rdf.model.*;
import org.apache.jena.vocabulary.DCTerms;
import org.apache.jena.vocabulary.VCARD;

public class Main {
    public static void main(String[] args) {

        // Create an empty RDF model
        Model model = ModelFactory.createDefaultModel();

        // URIs for the resources
        String professorPageUri = "https://www.uni-trier.de/universitaet/fachbereiche-faecher"
                + "/fachbereich-iv/faecher/informatikwissenschaften/professuren"
                + "/wirtschaftsinformatik-2/professur";

        // Create a blank node for Ralph Bergmann (the person)
        Resource ralphBergmann = model.createResource();

        // Create a blank node for Alexander Schultheis (the person)
        Resource alexanderSchultheis = model.createResource();

        // Create a resource for the professor's page
        Resource page = model.createResource(professorPageUri);

        // Create a blank node for the lecture "Semantic Technologies"
        Resource semanticTechnologies = model.createResource();

        // Create a blank node for the project seminar
        Resource projectSeminar = model.createResource();

        // Define custom properties
        Property givesLecture = model.createProperty("http://example.org/givesLecture");
        Property hasProjectSeminar = model.createProperty("http://example.org/hasProjectSeminar");
        Property hasAssignments = model.createProperty("http://example.org/hasAssignments");
        Property givesProjectSeminar = model.createProperty("http://example.org/givesProjectSeminar");

        // --- Original 3 statements ---

        // Statement 1: Ralph Bergmann is the creator of the professor's page
        model.add(ralphBergmann, DCTerms.creator, page);

        // Statement 2: Ralph Bergmann's name
        model.add(ralphBergmann, VCARD.FN, "Ralph Bergmann");

        // Statement 3: Ralph Bergmann's email
        model.add(ralphBergmann, VCARD.EMAIL, "bergmann@uni-trier.de");

        // --- 4 new statements ---

        // Statement 4: Ralph Bergmann gives the lecture Semantic Technologies
        model.add(ralphBergmann, givesLecture, semanticTechnologies);

        // Statement 5: The lecture Semantic Technologies has a project seminar
        model.add(semanticTechnologies, hasProjectSeminar, projectSeminar);

        // Statement 6: The project seminar of Semantic Technologies has 3 assignments
        model.add(projectSeminar, hasAssignments, model.createTypedLiteral(3));

        // Statement 7: Alexander Schultheis gives the project seminar of Semantic Technologies
        model.add(alexanderSchultheis, givesProjectSeminar, projectSeminar);

        // Statement 8: Alexander Schultheis's email
        model.add(alexanderSchultheis, VCARD.EMAIL, "Alexander.Schultheis@uni-trier.de");

        // Print in Turtle format
        System.out.println("=== TURTLE ===");
        model.write(System.out, "TURTLE");

        // Print in RDF/XML format (needed for W3C Validator)
        System.out.println("\n=== RDF/XML ===");
        model.write(System.out, "RDF/XML");
    }
}