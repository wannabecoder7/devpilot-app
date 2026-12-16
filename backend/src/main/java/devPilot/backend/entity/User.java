package devPilot.backend.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;//for primary keys

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Users")//name of this table
@Builder
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "github_id",unique = true, nullable = false)
    private Long githubId;

    @Column(name = "github_username",nullable = false, length = 100)
    private String githubUsername;

    @Column(name = "display_name",nullable = false, length = 200)
    private String displayName;

    @Column(name = "avatar_url",nullable = false,length = 500 )
    private String avatarUrl;

    @Column(name = "access_token",nullable = false, columnDefinition = "TEXT")
    private String accessToken;

    @Column(name = "token_scope",length = 500 )
    private String tokenScope;

    @Column(name = "created_at",nullable = false,updatable = false )
    private Instant createdAt;

    @PrePersist
    void onCreate(){
        if(createdAt == null){
            createdAt = Instant.now();
        }
    }
    
}
