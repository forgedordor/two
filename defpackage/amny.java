package defpackage;

import android.util.Base64;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import j$.time.Instant;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amny extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    Object i;
    Object j;
    long k;
    long l;
    int m;
    final /* synthetic */ amnz n;
    final /* synthetic */ ajna o;
    final /* synthetic */ amwf p;
    final /* synthetic */ ekgb q;
    final /* synthetic */ MessageId r;
    final /* synthetic */ elny s;
    final /* synthetic */ fhaz t;
    final /* synthetic */ List u;
    final /* synthetic */ MessageId v;
    final /* synthetic */ amie w;
    private /* synthetic */ Object x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amny(amnz amnzVar, ajna ajnaVar, amwf amwfVar, ekgb ekgbVar, MessageId messageId, amie amieVar, elny elnyVar, fhaz fhazVar, List list, MessageId messageId2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.n = amnzVar;
        this.o = ajnaVar;
        this.p = amwfVar;
        this.q = ekgbVar;
        this.r = messageId;
        this.w = amieVar;
        this.s = elnyVar;
        this.t = fhazVar;
        this.u = list;
        this.v = messageId2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amny) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v29, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0279, code lost:
    
        if (r2 != r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0243  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        amzy amzyVar;
        Object objC;
        fdkf fdkfVar;
        fdkf fdkfVar2;
        ajna ajnaVar;
        ekgb ekgbVar;
        Object objC2;
        ajna ajnaVar2;
        amzy amzyVar2;
        amwf amwfVar;
        ajlh ajlhVar;
        Object obj2;
        Object obj3;
        Object obj4;
        amzy amzyVar3;
        Object objC3;
        amwf amwfVar2;
        List list;
        ekgb ekgbVar2;
        long j;
        long j2;
        MessageId messageId;
        ajlt ajltVar;
        ajlh ajlhVar2;
        ajna ajnaVar3;
        ampn ampnVar;
        Object obj5;
        Object obj6;
        eyga eygaVarC;
        Object objC4;
        civc civcVar;
        String str;
        String str2;
        fcyl fcylVar = fcyl.a;
        int i = this.m;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.x;
            amnz amnzVar = this.n;
            fdkf fdkfVarC = fdil.c(fdjxVar, null, new amnw(amnzVar, null), 3);
            fdkf fdkfVarC2 = fdil.c(fdjxVar, null, new amnv(amnzVar, null), 3);
            fdkf fdkfVarC3 = fdil.c(fdjxVar, null, new amnx(this.v, amnzVar, null), 3);
            amzyVar = (amzy) amnzVar.q.a();
            ajna ajnaVar4 = this.o;
            this.x = fdkfVarC;
            this.a = fdkfVarC3;
            this.b = amzyVar;
            this.c = ajnaVar4;
            this.m = 1;
            objC = fdkfVarC2.c(this);
            if (objC != fcylVar) {
                fdkfVar = fdkfVarC;
                fdkfVar2 = fdkfVarC3;
                ajnaVar = ajnaVar4;
            }
            return fcylVar;
        }
        if (i == 1) {
            ajnaVar = (ajna) this.c;
            amzyVar = (amzy) this.b;
            fdkfVar2 = (fdkf) this.a;
            fdkf fdkfVar3 = (fdkf) this.x;
            fctl.b(obj);
            objC = obj;
            fdkfVar = fdkfVar3;
        } else {
            if (i == 2) {
                ekgb ekgbVar3 = (ekgb) this.e;
                amwfVar = (amwf) this.d;
                ajlh ajlhVar3 = (ajlh) this.c;
                ajna ajnaVar5 = (ajna) this.b;
                amzy amzyVar4 = (amzy) this.a;
                fdkfVar = (fdkf) this.x;
                fctl.b(obj);
                ekgbVar = ekgbVar3;
                amzyVar2 = amzyVar4;
                ajnaVar2 = ajnaVar5;
                ajlhVar = ajlhVar3;
                objC2 = obj;
                MessageId messageId2 = this.r;
                obj2 = this.w;
                obj3 = this.s;
                ajlt ajltVar2 = (ajlt) objC2;
                cogw cogwVar = this.n.b;
                long epochMilli = cogwVar.f().toEpochMilli();
                obj4 = this.t;
                List list2 = this.u;
                long jA = cogwVar.a();
                this.x = amzyVar2;
                this.a = ajnaVar2;
                this.b = ajlhVar;
                this.c = amwfVar;
                this.d = ekgbVar;
                this.e = ajltVar2;
                this.f = messageId2;
                this.g = obj2;
                this.h = obj3;
                this.i = obj4;
                this.j = list2;
                amzyVar3 = amzyVar2;
                amwf amwfVar3 = amwfVar;
                this.k = epochMilli;
                this.l = jA;
                this.m = 3;
                objC3 = fdkfVar.c(this);
                if (objC3 != fcylVar) {
                    amwfVar2 = amwfVar3;
                    list = list2;
                    ekgbVar2 = ekgbVar;
                    j = jA;
                    j2 = epochMilli;
                    messageId = messageId2;
                    ajltVar = ajltVar2;
                    ajlhVar2 = ajlhVar;
                    ajnaVar3 = ajnaVar2;
                    ampnVar = (ampn) objC3;
                    if (ampnVar == null) {
                    }
                    eiju eijuVarD = amzyVar3.d(ajnaVar3, ajlhVar2, amwfVar2, ekgbVar2, ajltVar, messageId, (amie) obj2, (elny) obj6, j2, j, (fhaz) obj5, list, eygaVarC);
                    eijuVarD.getClass();
                    this.x = null;
                    this.a = null;
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    this.h = null;
                    this.i = null;
                    this.j = null;
                    this.m = 4;
                    objC4 = fdxs.c(eijuVarD, this);
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                objC4 = obj;
                objC4.getClass();
                return objC4;
            }
            long j3 = this.l;
            long j4 = this.k;
            Object obj7 = this.j;
            obj4 = this.i;
            obj3 = this.h;
            obj2 = this.g;
            Object obj8 = this.f;
            ajlt ajltVar3 = (ajlt) this.e;
            ekgb ekgbVar4 = (ekgb) this.d;
            amwf amwfVar4 = (amwf) this.c;
            ajlh ajlhVar4 = (ajlh) this.b;
            ajna ajnaVar6 = (ajna) this.a;
            amzy amzyVar5 = (amzy) this.x;
            fctl.b(obj);
            amwfVar2 = amwfVar4;
            ekgbVar2 = ekgbVar4;
            j = j3;
            j2 = j4;
            list = obj7;
            amzyVar3 = amzyVar5;
            objC3 = obj;
            ajlhVar2 = ajlhVar4;
            ajnaVar3 = ajnaVar6;
            messageId = obj8;
            ajltVar = ajltVar3;
            ampnVar = (ampn) objC3;
            if (ampnVar == null) {
                civc civcVarA = civc.a();
                civa civaVar = civa.EMERGENCY_RCS_NAMESPACE;
                String str3 = (ampnVar.f == 0.0d || ampnVar.g == 0.0f) ? "circle" : "ellipsoid";
                if (fdbq.f(str3, "ellipsoid")) {
                    double d = ampnVar.c;
                    double d2 = ampnVar.d;
                    double d3 = ampnVar.f;
                    str = str3;
                    float f = ampnVar.e;
                    civcVar = civcVarA;
                    obj5 = obj4;
                    obj6 = obj3;
                    str2 = "<gs:Ellipsoid srsName=\"urn:ogc:def:crs:EPSG::4979\">\n            <gml:pos>" + d + " " + d2 + " " + d3 + "</gml:pos>\n            <gs:semiMajorAxis uom=\"urn:ogc:def:uom:EPSG::9001\">" + f + "</gs:semiMajorAxis>\n            <gs:semiMinorAxis uom=\"urn:ogc:def:uom:EPSG::9001\">" + f + "</gs:semiMinorAxis>\n            <gs:verticalAxis uom=\"urn:ogc:def:uom:EPSG::9001\">" + ampnVar.g + "</gs:verticalAxis>\n            <gs:orientation uom=\"urn:ogc:def:uom:EPSG::9102\">90</gs:orientation>\n          </gs:Ellipsoid>";
                } else {
                    civcVar = civcVarA;
                    str = str3;
                    obj5 = obj4;
                    obj6 = obj3;
                    str2 = "<gs:Circle srsName=\"urn:ogc:def:crs:EPSG::4326\">\n            <gml:pos>" + ampnVar.c + " " + ampnVar.d + "</gml:pos>\n            <gs:radius uom=\"urn:ogc:def:uom:EPSG::9001\">" + ampnVar.e + "</gs:radius>\n          </gs:Circle>";
                }
                evvp evvpVar = ampnVar.h;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                String str4 = String.format("<presence xmlns=\"urn:ietf:params:xml:ns:pidf\"\n         xmlns:gp=\"urn:ietf:params:xml:ns:pidf:geopriv10\"\n         xmlns:gml=\"http://www.opengis.net/gml\"\n         xmlns:con=\"urn:ietf:params:xml:ns:geopriv:conf\"\n         xmlns:gs=\"http://www.opengis.net/pidflo/1.0\">\n  <tuple id=\"%s\">\n    <status>\n      <gp:geopriv>\n        <gp:location-info>\n          %s\n          <con:confidence>68.0</con:confidence>\n        </gp:location-info>\n        <gp:usage-rules/>\n        <gp:method>%s</gp:method>\n      </gp:geopriv>\n    </status>\n    <timestamp>%s</timestamp>\n  </tuple>\n</presence>", Arrays.copyOf(new Object[]{str, str2, "DBH", Instant.ofEpochSecond(evvpVar.b)}, 4));
                str4.getClass();
                byte[] bytes = str4.getBytes(fdfy.a);
                bytes.getClass();
                String strEncodeToString = Base64.encodeToString(bytes, 2);
                strEncodeToString.getClass();
                civc civcVar2 = civcVar;
                civcVar2.e(civaVar, "location", strEncodeToString);
                eygaVarC = civcVar2.c();
            } else {
                obj5 = obj4;
                obj6 = obj3;
                eygaVarC = null;
            }
            eiju eijuVarD2 = amzyVar3.d(ajnaVar3, ajlhVar2, amwfVar2, ekgbVar2, ajltVar, messageId, (amie) obj2, (elny) obj6, j2, j, (fhaz) obj5, list, eygaVarC);
            eijuVarD2.getClass();
            this.x = null;
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.m = 4;
            objC4 = fdxs.c(eijuVarD2, this);
        }
        amwf amwfVar5 = this.p;
        ekgbVar = this.q;
        ajlh ajlhVar5 = (ajlh) objC;
        this.x = fdkfVar;
        this.a = amzyVar;
        this.b = ajnaVar;
        this.c = ajlhVar5;
        this.d = amwfVar5;
        this.e = ekgbVar;
        this.m = 2;
        objC2 = fdkfVar2.c(this);
        if (objC2 != fcylVar) {
            ajnaVar2 = ajnaVar;
            amzyVar2 = amzyVar;
            amwfVar = amwfVar5;
            ajlhVar = ajlhVar5;
            MessageId messageId22 = this.r;
            obj2 = this.w;
            obj3 = this.s;
            ajlt ajltVar22 = (ajlt) objC2;
            cogw cogwVar2 = this.n.b;
            long epochMilli2 = cogwVar2.f().toEpochMilli();
            obj4 = this.t;
            List list22 = this.u;
            long jA2 = cogwVar2.a();
            this.x = amzyVar2;
            this.a = ajnaVar2;
            this.b = ajlhVar;
            this.c = amwfVar;
            this.d = ekgbVar;
            this.e = ajltVar22;
            this.f = messageId22;
            this.g = obj2;
            this.h = obj3;
            this.i = obj4;
            this.j = list22;
            amzyVar3 = amzyVar2;
            amwf amwfVar32 = amwfVar;
            this.k = epochMilli2;
            this.l = jA2;
            this.m = 3;
            objC3 = fdkfVar.c(this);
            if (objC3 != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        amny amnyVar = new amny(this.n, this.o, this.p, this.q, this.r, this.w, this.s, this.t, this.u, this.v, fcxyVar);
        amnyVar.x = obj;
        return amnyVar;
    }
}
