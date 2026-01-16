package com.somed.nurblog.bootstrap;

import com.somed.nurblog.entity.Post;
import com.somed.nurblog.entity.Role;
import com.somed.nurblog.entity.Tag;
import com.somed.nurblog.entity.User;
import com.somed.nurblog.repository.PostRepository;
import com.somed.nurblog.repository.RoleRepository;
import com.somed.nurblog.repository.TagRepository;
import com.somed.nurblog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DBSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PostRepository postRepository;
    private final TagRepository tagRepository;

    @Override
    public void run(String... args) {
        Role userRole = new Role(null, "USER");
        roleRepository.save(userRole);
        Role adminRole = new Role(null, "ADMIN");
        roleRepository.save(adminRole);

        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("password");
        admin.setEmail("example@gmail.com");
        admin.setRoles(Set.of(userRole, adminRole));
        userRepository.save(admin);

        User somed = new User();
        somed.setUsername("somed");
        somed.setPassword("somed_password");
        somed.setEmail("somed@gmail.com");
        somed.setRoles(Set.of(userRole));
        userRepository.save(somed);

        User rush = new User();
        rush.setUsername("rush");
        rush.setPassword("rush_password");
        rush.setEmail("rush@gmail.com");
        rush.setRoles(Set.of(userRole));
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
