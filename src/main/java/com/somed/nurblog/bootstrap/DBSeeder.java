package com.somed.nurblog.bootstrap;

import com.somed.nurblog.entity.Post;
import com.somed.nurblog.entity.Tag;
import com.somed.nurblog.entity.User;
import com.somed.nurblog.repository.PostRepository;
import com.somed.nurblog.repository.TagRepository;
import com.somed.nurblog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DBSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final TagRepository tagRepository;

    @Override
    public void run(String... args) {

        User admin = new User();
        admin.setKeycloakId("id1");
        admin.setProfileImageUrl("/image");
        admin.setCreatedAt(LocalDateTime.now());
        userRepository.save(admin);

        User somed = new User();
        somed.setKeycloakId("id2");
        somed.setProfileImageUrl("/image");
        somed.setCreatedAt(LocalDateTime.now());
        userRepository.save(somed);

        User rush = new User();
        rush.setKeycloakId("id3");
        rush.setProfileImageUrl("/image");
        rush.setCreatedAt(LocalDateTime.now());
        userRepository.save(rush);

        Tag tagProgramming = new Tag();
        tagProgramming.setName("programming");
        tagRepository.save(tagProgramming);

        Tag tagFunny = new Tag();
        tagFunny.setName("funny");
        tagRepository.save(tagFunny);

        Tag tagOther = new Tag();
        tagOther.setName("other");
        tagRepository.save(tagOther);

        Post post1 = new Post();
        post1.setAuthor(somed);
        post1.setTitle("Why use java instead of python?");
        post1.setContent("Because java tastes better than python");
        post1.setTags(Set.of(tagProgramming, tagFunny));
        postRepository.save(post1);

        Post post2 = new Post();
        post2.setAuthor(somed);
        post2.setTitle("Idk");
        post2.setContent("Run out of creativity at this point sry");
        post1.setTags(Set.of(tagOther, tagFunny));
        postRepository.save(post2);
    }
}
