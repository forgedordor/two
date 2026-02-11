package defpackage;

import android.os.SystemClock;
import android.telephony.PhoneNumberUtils;
import com.google.android.ims.rcsservice.contacts.CapabilitiesUpdateEvent;
import com.google.android.ims.rcsservice.contacts.ContactsServiceResult;
import com.google.android.ims.rcsservice.contacts.ImsCapabilities;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.Optional;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgxb {
    public dfys a;
    public dgxi b;
    public final dgxf c;
    private final dhgz e;
    private final dfdv f;
    private final ExecutorService g;
    private final crmx i;
    private final dfze j;
    private final Map h = DesugarCollections.synchronizedMap(new HashMap());
    public final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgxb(dhgz dhgzVar, dfdv dfdvVar, crmx crmxVar, dgxf dgxfVar, ExecutorService executorService, dfze dfzeVar) {
        this.e = dhgzVar;
        this.f = dfdvVar;
        this.i = crmxVar;
        this.c = dgxfVar;
        this.g = executorService;
        this.j = dfzeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ImsCapabilities g() {
        ImsCapabilities imsCapabilities = new ImsCapabilities(dgwx.a);
        imsCapabilities.e(true);
        imsCapabilities.c = true;
        return imsCapabilities;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ContactsServiceResult a(String str) {
        return b(str, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ContactsServiceResult b(String str, int i) {
        String strX;
        dgxa dgxaVar;
        long j = -1;
        if (dfpk.s()) {
            e(-1L, str, g());
            return new ContactsServiceResult(-1L, 0, null);
        }
        if (PhoneNumberUtils.isGlobalPhoneNumber(str)) {
            if (!dfog.w()) {
                strX = this.i.x(str);
            }
            Map map = this.h;
            dgxaVar = (dgxa) map.get(strX);
            if (!Objects.isNull(dgxaVar)) {
                if (SystemClock.elapsedRealtime() > dgxaVar.c + dgxa.a) {
                    map.remove(strX);
                } else {
                    j = dgxaVar.b;
                }
            }
            if (j <= 0) {
                dhja.c("Capabilities request for %s is already pending.", dhiz.USER_ID.c(str));
                return new ContactsServiceResult(j, 0, null);
            }
            Optional optionalEmpty = Optional.empty();
            if (i == 0) {
                optionalEmpty = this.c.c(strX);
            }
            long jB = this.e.b();
            if (optionalEmpty.isPresent() && ((dgwx) optionalEmpty.get()).N()) {
                e(jB, strX, (ImsCapabilities) optionalEmpty.get());
                return new ContactsServiceResult(jB, 0, null);
            }
            if (this.j.d != 1) {
                return new ContactsServiceResult(3, "Cannot refresh subscriber status because no network connection is available.");
            }
            if (Objects.isNull(this.a) || !this.a.m()) {
                return new ContactsServiceResult(4, "Currently not registered to IMS");
            }
            if (!this.d.get()) {
                return new ContactsServiceResult(2, "CapabilitiesDiscovery is not started.");
            }
            map.put(strX, new dgxa(jB));
            this.g.submit(new dgwz(this, strX, jB));
            return new ContactsServiceResult(jB, 0, null);
        }
        if (!dhim.c(str)) {
            return new ContactsServiceResult(11, "User ID " + dhiz.USER_ID.c(str) + " is not valid");
        }
        strX = str;
        Map map2 = this.h;
        dgxaVar = (dgxa) map2.get(strX);
        if (!Objects.isNull(dgxaVar)) {
        }
        if (j <= 0) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ImsCapabilities c(String str) {
        return dfpk.s() ? g() : (ImsCapabilities) this.c.c(str).orElseGet(new Supplier() { // from class: dgwy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImsCapabilities(this.a.c.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(long j, String str, ImsCapabilities imsCapabilities) {
        this.h.remove(str);
        this.c.e(str, imsCapabilities);
        e(j, str, imsCapabilities);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(long j, String str, ImsCapabilities imsCapabilities) {
        if (!imsCapabilities.c) {
            ImsCapabilities imsCapabilitiesC = c(str);
            imsCapabilities.s(imsCapabilitiesC.u());
            imsCapabilities.i(imsCapabilitiesC.B());
        }
        this.f.c(new CapabilitiesUpdateEvent(j, str, dgxd.a(imsCapabilities)), dhjl.CAPABILITIES_DISCOVERY);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        this.d.set(false);
        this.h.clear();
    }
}
