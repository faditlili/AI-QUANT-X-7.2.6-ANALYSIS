package com.aiquantx.core;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelContracts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/aiquantx/core/ModelDescriptor;", "", "id", "Lcom/aiquantx/core/ModelId;", "displayName", "", "fileName", "expectedSha256", "expectedSizeBytes", "", "role", "Lcom/aiquantx/core/ModelRole;", "<init>", "(Lcom/aiquantx/core/ModelId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/aiquantx/core/ModelRole;)V", "getId", "()Lcom/aiquantx/core/ModelId;", "getDisplayName", "()Ljava/lang/String;", "getFileName", "getExpectedSha256", "getExpectedSizeBytes", "()J", "getRole", "()Lcom/aiquantx/core/ModelRole;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "core"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class ModelDescriptor {
    private final String displayName;
    private final String expectedSha256;
    private final long expectedSizeBytes;
    private final String fileName;
    private final ModelId id;
    private final ModelRole role;

    public static /* synthetic */ ModelDescriptor copy$default(ModelDescriptor modelDescriptor, ModelId modelId, String str, String str2, String str3, long j, ModelRole modelRole, int i, Object obj) {
        if ((i & 1) != 0) {
            modelId = modelDescriptor.id;
        }
        if ((i & 2) != 0) {
            str = modelDescriptor.displayName;
        }
        if ((i & 4) != 0) {
            str2 = modelDescriptor.fileName;
        }
        if ((i & 8) != 0) {
            str3 = modelDescriptor.expectedSha256;
        }
        if ((i & 16) != 0) {
            j = modelDescriptor.expectedSizeBytes;
        }
        if ((i & 32) != 0) {
            modelRole = modelDescriptor.role;
        }
        ModelRole modelRole2 = modelRole;
        long j2 = j;
        return modelDescriptor.copy(modelId, str, str2, str3, j2, modelRole2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModelId getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpectedSha256() {
        return this.expectedSha256;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpectedSizeBytes() {
        return this.expectedSizeBytes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ModelRole getRole() {
        return this.role;
    }

    public final ModelDescriptor copy(ModelId id, String displayName, String fileName, String expectedSha256, long expectedSizeBytes, ModelRole role) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(expectedSha256, "expectedSha256");
        Intrinsics.checkNotNullParameter(role, "role");
        return new ModelDescriptor(id, displayName, fileName, expectedSha256, expectedSizeBytes, role);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelDescriptor)) {
            return false;
        }
        ModelDescriptor modelDescriptor = (ModelDescriptor) other;
        return this.id == modelDescriptor.id && Intrinsics.areEqual(this.displayName, modelDescriptor.displayName) && Intrinsics.areEqual(this.fileName, modelDescriptor.fileName) && Intrinsics.areEqual(this.expectedSha256, modelDescriptor.expectedSha256) && this.expectedSizeBytes == modelDescriptor.expectedSizeBytes && this.role == modelDescriptor.role;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.expectedSha256.hashCode()) * 31) + Long.hashCode(this.expectedSizeBytes)) * 31) + this.role.hashCode();
    }

    public String toString() {
        return "ModelDescriptor(id=" + this.id + ", displayName=" + this.displayName + ", fileName=" + this.fileName + ", expectedSha256=" + this.expectedSha256 + ", expectedSizeBytes=" + this.expectedSizeBytes + ", role=" + this.role + ")";
    }

    public ModelDescriptor(ModelId id, String displayName, String fileName, String expectedSha256, long expectedSizeBytes, ModelRole role) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(expectedSha256, "expectedSha256");
        Intrinsics.checkNotNullParameter(role, "role");
        this.id = id;
        this.displayName = displayName;
        this.fileName = fileName;
        this.expectedSha256 = expectedSha256;
        this.expectedSizeBytes = expectedSizeBytes;
        this.role = role;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModelDescriptor(ModelId modelId, String str, String str2, String str3, long j, ModelRole modelRole, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        ModelRole modelRole2;
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = 0;
        }
        if ((i & 32) == 0) {
            modelRole2 = modelRole;
        } else {
            modelRole2 = ModelRole.PRIMARY;
        }
        this(modelId, str, str2, str3, j2, modelRole2);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getExpectedSha256() {
        return this.expectedSha256;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final ModelId getId() {
        return this.id;
    }

    public final long getExpectedSizeBytes() {
        return this.expectedSizeBytes;
    }

    public final ModelRole getRole() {
        return this.role;
    }
}
