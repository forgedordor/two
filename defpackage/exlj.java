package defpackage;

import java.io.File;
import java.io.FilenameFilter;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class exlj implements FilenameFilter {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("XenoEffectBuilderSandboxes");
    }
}
