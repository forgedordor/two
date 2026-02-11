package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.google.android.apps.messaging.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtka implements kal {
    public static final dtka a = new dtka();
    public static final Paint b = new Paint();
    private static final Map c = new LinkedHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dtka() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final File c(ParcelFileDescriptor parcelFileDescriptor) throws ErrnoException {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kal
    public final Typeface a(Context context, kam kamVar) {
        context.getClass();
        kamVar.getClass();
        Objects.toString(kamVar);
        throw new IllegalStateException("GoogleFont only support async loading: ".concat(kamVar.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.kal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, kam kamVar, fcxy fcxyVar) throws Throwable {
        dtjx dtjxVar;
        boolean z;
        String str;
        Object obj;
        boolean z2;
        if (fcxyVar instanceof dtjx) {
            dtjxVar = (dtjx) fcxyVar;
            int i = dtjxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dtjxVar.d = i - Integer.MIN_VALUE;
            } else {
                dtjxVar = new dtjx(this, fcxyVar);
            }
        }
        dtjx dtjxVar2 = dtjxVar;
        Object objA = dtjxVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dtjxVar2.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (!(kamVar instanceof dtju)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            boolean z3 = Build.VERSION.SDK_INT >= 29;
            if (z3) {
                dtju dtjuVar = (dtju) kamVar;
                Typeface typeface = (Typeface) c.get(dtjuVar.g);
                if (typeface != null) {
                    Paint paint = b;
                    paint.setTypeface(typeface);
                    paint.setFontVariationSettings(dtjt.a(dtjuVar.f.a, context));
                    return paint.getTypeface();
                }
            }
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            dtjp dtjpVar = ((dtju) kamVar).c;
            Resources resources = context.getResources();
            resources.getClass();
            String str2 = dtjpVar.a;
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str2, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: ".concat(str2));
            }
            String str3 = dtjpVar.b;
            if (!fdbq.f(providerInfoResolveContentProvider.packageName, str3)) {
                throw new PackageManager.NameNotFoundException(a.n(str3, str2, "Found content provider ", ", but package was not "));
            }
            Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                byte[] byteArray = signature.toByteArray();
                byteArray.getClass();
                arrayList.add(byteArray);
            }
            Comparator comparator = dtjn.a;
            Collections.sort(arrayList, comparator);
            List listA = kyo.a(resources, R.array.com_google_android_gms_fonts_certs);
            listA.getClass();
            int size = listA.size();
            int i3 = 0;
            loop1: while (true) {
                if (i3 >= size) {
                    z = z3;
                    providerInfoResolveContentProvider = null;
                    break;
                }
                ArrayList arrayList2 = new ArrayList((Collection) listA.get(i3));
                Collections.sort(arrayList2, comparator);
                if (arrayList.size() == arrayList2.size()) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        z2 = z3;
                        if (Arrays.equals((byte[]) arrayList.get(i4), (byte[]) arrayList2.get(i4))) {
                            i4++;
                            z3 = z2;
                        }
                    }
                    z = z3;
                    break loop1;
                }
                z2 = z3;
                i3++;
                z3 = z2;
            }
            if (providerInfoResolveContentProvider == null || (str = providerInfoResolveContentProvider.authority) == null) {
                throw new IllegalArgumentException("Bad certificates");
            }
            dtjz dtjzVar = new dtjz(context, kamVar, z, str, null);
            dtjxVar2.a = kamVar;
            dtjxVar2.d = 1;
            objA = fdjy.a(dtjzVar, dtjxVar2);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = kamVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = dtjxVar2.a;
            fctl.b(objA);
        }
        Typeface typeface2 = (Typeface) objA;
        if (typeface2 != null) {
            c.put(((dtju) obj).g, typeface2);
        }
        return typeface2;
    }
}
