package defpackage;

import java.io.IOException;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cohd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final Object a(String str, Supplier supplier) throws IOException {
        eieu eieuVarA = eiiy.a(str);
        try {
            Object obj = supplier.get();
            fczl.a(eieuVarA, null);
            return obj;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void b(String str, Runnable runnable) throws IOException {
        eieu eieuVarA = eiiy.a(str);
        try {
            runnable.run();
            fczl.a(eieuVarA, null);
        } finally {
        }
    }
}
