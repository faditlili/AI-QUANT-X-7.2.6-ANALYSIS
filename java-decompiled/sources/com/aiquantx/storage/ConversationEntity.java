package com.aiquantx.storage;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationEntity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/aiquantx/storage/ConversationEntity;", "", "id", "", "modelId", "title", "createdAtEpochMillis", "", "updatedAtEpochMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getId", "()Ljava/lang/String;", "getModelId", "getTitle", "getCreatedAtEpochMillis", "()J", "getUpdatedAtEpochMillis", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "storage"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class ConversationEntity {
    private final long createdAtEpochMillis;
    private final String id;
    private final String modelId;
    private final String title;
    private final long updatedAtEpochMillis;

    public static /* synthetic */ ConversationEntity copy$default(ConversationEntity conversationEntity, String str, String str2, String str3, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = conversationEntity.modelId;
        }
        if ((i & 4) != 0) {
            str3 = conversationEntity.title;
        }
        if ((i & 8) != 0) {
            j = conversationEntity.createdAtEpochMillis;
        }
        if ((i & 16) != 0) {
            j2 = conversationEntity.updatedAtEpochMillis;
        }
        long j3 = j2;
        String str4 = str3;
        return conversationEntity.copy(str, str2, str4, j, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAtEpochMillis() {
        return this.createdAtEpochMillis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAtEpochMillis() {
        return this.updatedAtEpochMillis;
    }

    public final ConversationEntity copy(String id, String modelId, String title, long createdAtEpochMillis, long updatedAtEpochMillis) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ConversationEntity(id, modelId, title, createdAtEpochMillis, updatedAtEpochMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationEntity)) {
            return false;
        }
        ConversationEntity conversationEntity = (ConversationEntity) other;
        return Intrinsics.areEqual(this.id, conversationEntity.id) && Intrinsics.areEqual(this.modelId, conversationEntity.modelId) && Intrinsics.areEqual(this.title, conversationEntity.title) && this.createdAtEpochMillis == conversationEntity.createdAtEpochMillis && this.updatedAtEpochMillis == conversationEntity.updatedAtEpochMillis;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.modelId.hashCode()) * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.createdAtEpochMillis)) * 31) + Long.hashCode(this.updatedAtEpochMillis);
    }

    public String toString() {
        return "ConversationEntity(id=" + this.id + ", modelId=" + this.modelId + ", title=" + this.title + ", createdAtEpochMillis=" + this.createdAtEpochMillis + ", updatedAtEpochMillis=" + this.updatedAtEpochMillis + ")";
    }

    public ConversationEntity(String id, String modelId, String title, long createdAtEpochMillis, long updatedAtEpochMillis) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.modelId = modelId;
        this.title = title;
        this.createdAtEpochMillis = createdAtEpochMillis;
        this.updatedAtEpochMillis = updatedAtEpochMillis;
    }

    public final String getId() {
        return this.id;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getCreatedAtEpochMillis() {
        return this.createdAtEpochMillis;
    }

    public final long getUpdatedAtEpochMillis() {
        return this.updatedAtEpochMillis;
    }
}
