package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageEntity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/aiquantx/storage/MessageEntity;", "", "id", "", "conversationId", "role", "content", "createdAtEpochMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getConversationId", "getRole", "getContent", "getCreatedAtEpochMillis", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class MessageEntity {
    private final String content;
    private final String conversationId;
    private final long createdAtEpochMillis;
    private final String id;
    private final String role;

    public static /* synthetic */ MessageEntity copy$default(MessageEntity messageEntity, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = messageEntity.conversationId;
        }
        if ((i & 4) != 0) {
            str3 = messageEntity.role;
        }
        if ((i & 8) != 0) {
            str4 = messageEntity.content;
        }
        if ((i & 16) != 0) {
            j = messageEntity.createdAtEpochMillis;
        }
        long j2 = j;
        return messageEntity.copy(str, str2, str3, str4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedAtEpochMillis() {
        return this.createdAtEpochMillis;
    }

    public final MessageEntity copy(String id, String conversationId, String role, String content, long createdAtEpochMillis) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        return new MessageEntity(id, conversationId, role, content, createdAtEpochMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageEntity)) {
            return false;
        }
        MessageEntity messageEntity = (MessageEntity) other;
        return Intrinsics.areEqual(this.id, messageEntity.id) && Intrinsics.areEqual(this.conversationId, messageEntity.conversationId) && Intrinsics.areEqual(this.role, messageEntity.role) && Intrinsics.areEqual(this.content, messageEntity.content) && this.createdAtEpochMillis == messageEntity.createdAtEpochMillis;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.role.hashCode()) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.createdAtEpochMillis);
    }

    public String toString() {
        return "MessageEntity(id=" + this.id + ", conversationId=" + this.conversationId + ", role=" + this.role + ", content=" + this.content + ", createdAtEpochMillis=" + this.createdAtEpochMillis + ")";
    }

    public MessageEntity(String id, String conversationId, String role, String content, long createdAtEpochMillis) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.conversationId = conversationId;
        this.role = role;
        this.content = content;
        this.createdAtEpochMillis = createdAtEpochMillis;
        if (!SetsKt.setOf((Object[]) new String[]{"user", "assistant", "system"}).contains(this.role)) {
            throw new IllegalArgumentException("Unsupported message role".toString());
        }
        if (!(this.content.length() <= 200000)) {
            throw new IllegalArgumentException("Message exceeds the local storage limit".toString());
        }
    }

    public final String getId() {
        return this.id;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getCreatedAtEpochMillis() {
        return this.createdAtEpochMillis;
    }
}
