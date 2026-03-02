package com.pupilary.provider.domain;

import com.pupilary.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.sound.sampled.AudioFileFormat;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * @author takesi
 */
@Data
@Entity
@Table(name = "oauth2_client")
@EntityListeners(AudioFileFormat.class)
public class OAuth2Client extends BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "client_id", unique = true, nullable = false, length = 100)
    private String clientId;

    @Column(name = "client_secret", nullable = false, length = 200)
    private String clientSecret;

    @Column(name = "client_name", nullable = false, length = 200)
    private String clientName;

    @Column(name = "client_authentication_methods", length = 1000)
    private String clientAuthenticationMethods;

    @Column(name = "authorization_grant_types", length = 1000)
    private String authorizationGrantTypes;

    @Column(name = "redirect_uris", length = 2000)
    private String redirectUris;

    @Column(name = "post_logout_redirect_uris", length = 2000)
    private String postLogoutRedirectUris;

    @Column(name = "scopes", length = 1000)
    private String scopes;

    @Column(name = "client_settings", columnDefinition = "TEXT")
    private String clientSettings;

    @Column(name = "token_settings", columnDefinition = "TEXT")
    private String tokenSettings;

    @Column(name = "require_proof_key")
    private boolean requireProofKey = true;

    @Column(name = "require_authorization_consent")
    private boolean requireAuthorizationConsent = true;

    @Column(name = "jwk_set_url", length = 500)
    private String jwkSetUrl;

    @Column(name = "client_uri", length = 500)
    private String clientUri;

    @Column(name = "logo_uri", length = 500)
    private String logoUri;

    @Column(name = "policy_uri", length = 500)
    private String policyUri;

    @Column(name = "tos_uri", length = 500)
    private String tosUri;

    @Column(name = "contacts", length = 1000)
    private String contacts;

    @Enumerated(EnumType.STRING)
    @Column(name = "application_type", length = 20)
    private ApplicationType applicationType = ApplicationType.WEB;

    @Enumerated(EnumType.STRING)
    @Column(name = "client_type", length = 20)
    private ClientType clientType = ClientType.CONFIDENTIAL;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private ClientStatus status = ClientStatus.ACTIVE;

    @Column(name = "rate_limit_per_minute")
    private Integer rateLimitPerMinute = 100;

    @Column(name = "allowed_ip_ranges", length = 1000)
    private String allowedIpRanges;

    @Column(name = "allowed_origins", length = 1000)
    private String allowedOrigins;

    @Column(name = "metadata", columnDefinition = "JSON")
    private String metadata;

    @Column(name = "expires_time")
    private LocalDateTime expiresTime;

//    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<ClientSecret> clientSecrets = new HashSet<>();
//
//    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<ClientRedirectUri> redirectUriList = new HashSet<>();
//
//    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private Set<ClientScope> scopeList = new HashSet<>();

    public enum ApplicationType {
        WEB, NATIVE, BROWSER_BASED
    }

    public enum ClientType {
        CONFIDENTIAL, PUBLIC
    }

    public enum ClientStatus {
        ACTIVE, INACTIVE, SUSPENDED, REVOKED, PENDING
    }

}
