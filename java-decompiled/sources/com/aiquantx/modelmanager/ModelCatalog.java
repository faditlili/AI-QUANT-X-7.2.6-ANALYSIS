package com.aiquantx.modelmanager;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.aiquantx.core.ModelDescriptor;
import com.aiquantx.core.ModelId;
import com.aiquantx.core.ModelRole;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/aiquantx/modelmanager/ModelCatalog;", "", "<init>", "()V", "QWEN_SHA256", "", "QWEN_FILE_NAME", "QWEN_SIZE_BYTES", "", "REVIEWER_SHA256", "REVIEWER_FILE_NAME", "REVIEWER_SIZE_BYTES", "qwen", "Lcom/aiquantx/core/ModelDescriptor;", "getQwen", "()Lcom/aiquantx/core/ModelDescriptor;", "reviewer", "getReviewer", "all", "", "getAll", "()Ljava/util/List;", "byId", "id", "Lcom/aiquantx/core/ModelId;", "expectedSizeForSha", "sha256", "model-manager"}, k = 1, mv = {2, 2, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ModelCatalog {
    public static final ModelCatalog INSTANCE = new ModelCatalog();
    public static final String QWEN_FILE_NAME = "Qwen3.5-2B-Q4_K_M.gguf";
    public static final String QWEN_SHA256 = "aaf42c8b7c3cab2bf3d69c355048d4a0ee9973d48f16c731c0520ee914699223";
    public static final long QWEN_SIZE_BYTES = 1280835840;
    private static final ModelDescriptor qwen = new ModelDescriptor(ModelId.QWEN_3_5_2B, "Qwen3.5-2B", QWEN_FILE_NAME, QWEN_SHA256, QWEN_SIZE_BYTES, ModelRole.PRIMARY);
    public static final String REVIEWER_FILE_NAME = "Qwen3-0.6B-Q4_K_M.gguf";
    public static final String REVIEWER_SHA256 = "373db06783953f0981572d008f183eb2167b93304f5adbf7c4ce6ed6a91ee437";
    public static final long REVIEWER_SIZE_BYTES = 484220288;
    private static final ModelDescriptor reviewer = new ModelDescriptor(ModelId.QWEN_3_0_6B_REVIEWER, "Qwen3-0.6B مساعد تجريبي", REVIEWER_FILE_NAME, REVIEWER_SHA256, REVIEWER_SIZE_BYTES, ModelRole.REVIEWER);
    private static final List<ModelDescriptor> all = CollectionsKt.listOf((Object[]) new ModelDescriptor[]{qwen, reviewer});

    private ModelCatalog() {
    }

    public final ModelDescriptor getQwen() {
        return qwen;
    }

    public final ModelDescriptor getReviewer() {
        return reviewer;
    }

    public final List<ModelDescriptor> getAll() {
        return all;
    }

    public final ModelDescriptor byId(ModelId id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = all;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ModelDescriptor it2 = (ModelDescriptor) element$iv;
            if (it2.getId() == id) {
                return (ModelDescriptor) element$iv;
            }
        }
        element$iv = null;
        return (ModelDescriptor) element$iv;
    }

    public final long expectedSizeForSha(String sha256) {
        Object element$iv;
        ModelDescriptor it;
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Iterable $this$firstOrNull$iv = all;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelDescriptor) element$iv;
        } while (!StringsKt.equals(it.getExpectedSha256(), sha256, true));
        ModelDescriptor modelDescriptor = (ModelDescriptor) element$iv;
        if (modelDescriptor != null) {
            return modelDescriptor.getExpectedSizeBytes();
        }
        return -1L;
    }
}
