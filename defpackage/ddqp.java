package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.internal.ICreator;
import com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddqp {
    private static final String a = "ddqp";
    private static boolean b = false;
    private static ddqo c = ddqo.LEGACY;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ddqp() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void a(Context context) {
        b(context, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(15:50|10|45|11|(1:13)|14|15|(8:17|(1:(0)(1:21))|47|23|(1:25)|26|30|(3:32|33|34))|22|47|23|(0)|26|30|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        android.util.Log.e(defpackage.ddqp.a, "Failed to retrieve renderer type or log initialization.", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[Catch: RemoteException -> 0x0069, all -> 0x009a, TryCatch #1 {RemoteException -> 0x0069, blocks: (B:23:0x0057, B:25:0x005d, B:26:0x0061), top: B:47:0x0057, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088 A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:7:0x0021, B:10:0x0028, B:11:0x002c, B:13:0x003d, B:15:0x0045, B:17:0x004b, B:23:0x0057, B:25:0x005d, B:26:0x0061, B:30:0x0071, B:32:0x0088, B:29:0x006a, B:38:0x0092, B:39:0x0097), top: B:49:0x0003, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void b(Context context, ddqo ddqoVar, czdt czdtVar) {
        dclh.n(context, "Context is null");
        Log.d(a, "preferredRenderer: ".concat(String.valueOf(String.valueOf(ddqoVar))));
        if (!b) {
            try {
                ICreator iCreatorB = ddrb.b(context, ddqoVar);
                try {
                    ICameraUpdateFactoryDelegate iCameraUpdateFactoryDelegateNewCameraUpdateFactoryDelegate = iCreatorB.newCameraUpdateFactoryDelegate();
                    dclh.m(iCameraUpdateFactoryDelegateNewCameraUpdateFactoryDelegate);
                    ddqe.a = iCameraUpdateFactoryDelegateNewCameraUpdateFactoryDelegate;
                    IBitmapDescriptorFactoryDelegate iBitmapDescriptorFactoryDelegateNewBitmapDescriptorFactoryDelegate = iCreatorB.newBitmapDescriptorFactoryDelegate();
                    if (ddrd.a == null) {
                        dclh.n(iBitmapDescriptorFactoryDelegateNewBitmapDescriptorFactoryDelegate, "delegate must not be null");
                        ddrd.a = iBitmapDescriptorFactoryDelegateNewBitmapDescriptorFactoryDelegate;
                    }
                    int i = 1;
                    b = true;
                    if (ddqoVar != null) {
                        int iOrdinal = ddqoVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                i = 2;
                            }
                        }
                        if (iCreatorB.getRendererType() == 2) {
                            c = ddqo.LATEST;
                        }
                        iCreatorB.logInitialization(ObjectWrapper.wrap(context), i);
                        Log.d(a, "loadedRenderer: ".concat(String.valueOf(String.valueOf(c))));
                        if (czdtVar != null) {
                            czdtVar.a(c);
                            return;
                        }
                    }
                    i = 0;
                    if (iCreatorB.getRendererType() == 2) {
                    }
                    iCreatorB.logInitialization(ObjectWrapper.wrap(context), i);
                    Log.d(a, "loadedRenderer: ".concat(String.valueOf(String.valueOf(c))));
                    if (czdtVar != null) {
                    }
                } catch (RemoteException e) {
                    throw new ddrw(e);
                }
            } catch (dcen unused) {
            }
        } else if (czdtVar != null) {
            czdtVar.a(c);
        }
    }
}
