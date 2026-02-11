package defpackage;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebzh implements ebzb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(ebyy ebyyVar, Class cls, String str) {
        try {
            try {
                ebyyVar.b(cls, Class.forName(str).getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Failed to instantiate ".concat(str), e);
            } catch (InstantiationException e2) {
                throw new IllegalStateException("Failed to instantiate ".concat(str), e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("Failed to instantiate ".concat(str), e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("Failed to instantiate ".concat(str), e4);
            }
        } catch (ClassNotFoundException e5) {
            if (Log.isLoggable("Binder", 5)) {
                Log.w("Binder", "Cannot find ".concat(str), e5);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // defpackage.ebzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, ebyy ebyyVar) throws ClassNotFoundException {
        try {
            try {
                ebzj ebzjVar = (ebzj) Class.forName("gen_binder.root.RootModule$Generated").newInstance();
                boolean z = ebyyVar.c;
                ebyyVar.b.add(ebzjVar);
                ebzjVar.b();
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Binder", 5)) {
                    Log.w("Binder", "To use Binder more efficiently, your android_binary target should include \"//java/com/google/android/libraries/stitch/binder:rootmodule\" in srcs.");
                }
                b(ebyyVar, ebzf.class, "gen_binder.root.RootActivityModule$Generated$Factory");
                b(ebyyVar, ebzi.class, "gen_binder.root.RootFragmentModule$Generated$Factory");
                synchronized (ebyyVar) {
                }
            }
        } catch (ClassNotFoundException unused2) {
            ejwl.l(Class.forName("com.google.android.apps.photos.PhotosApplication").isInstance(context.getApplicationContext()));
            if (Log.isLoggable("Binder", 5)) {
            }
            b(ebyyVar, ebzf.class, "gen_binder.root.RootActivityModule$Generated$Factory");
            b(ebyyVar, ebzi.class, "gen_binder.root.RootFragmentModule$Generated$Factory");
            synchronized (ebyyVar) {
            }
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Failed to instantiate root module gen_binder.root.RootModule$Generated", e);
        } catch (InstantiationException e2) {
            throw new IllegalStateException("Failed to instantiate root module gen_binder.root.RootModule$Generated", e2);
        }
        b(ebyyVar, ebzf.class, "gen_binder.root.RootActivityModule$Generated$Factory");
        b(ebyyVar, ebzi.class, "gen_binder.root.RootFragmentModule$Generated$Factory");
        synchronized (ebyyVar) {
            if (ebyyVar.d instanceof ebzk) {
                ebyyVar.d = new ebzd();
            }
        }
    }
}
