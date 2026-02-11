package defpackage;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwmr {
    private static final eksp b = eksp.c("BugleMessageView");
    public final fduf a;
    private final fdjx c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwmr(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.a = fdvf.a((Map) cwmu.a.a());
        auvw.k(fdjxVar, null, null, new cwmq(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        cwms cwmsVar;
        if (fcxyVar instanceof cwms) {
            cwmsVar = (cwms) fcxyVar;
            int i = cwmsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwmsVar.c = i - Integer.MIN_VALUE;
            } else {
                cwmsVar = new cwms(this, fcxyVar);
            }
        }
        Object objHJ = cwmsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cwmsVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objHJ);
                ejgz ejgzVar = (ejgz) ejha.a.createBuilder();
                ejhb ejhbVar = (ejhb) ejhc.a.createBuilder();
                ejhbVar.copyOnWrite();
                ejhc ejhcVar = (ejhc) ejhbVar.instance;
                ejhcVar.b |= 2;
                ejhcVar.d = "animated_emoji";
                ejhbVar.copyOnWrite();
                ejhc ejhcVar2 = (ejhc) ejhbVar.instance;
                ejhcVar2.b |= 1;
                ejhcVar2.c = "animated_emojis_mapping.json";
                ejgzVar.copyOnWrite();
                ejha ejhaVar = (ejha) ejgzVar.instance;
                ejhc ejhcVar3 = (ejhc) ejhbVar.build();
                ejhcVar3.getClass();
                ejhaVar.c = ejhcVar3;
                ejhaVar.b |= 1;
                evsn evsnVarBuild = ejgzVar.build();
                evsnVarBuild.getClass();
                fcyh fcyhVarB = auus.b(((ejly) this.d.b()).c((ejha) evsnVarBuild), this.c);
                cwmsVar.c = 1;
                objHJ = ((fdme) fcyhVarB).hJ(cwmsVar);
                if (objHJ == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objHJ);
            }
            String string = esyo.b(new InputStreamReader((InputStream) objHJ, fdfy.a)).toString();
            string.getClass();
            return (Map) new esyd().j(string, new etcz<Map<String, ? extends String>>() { // from class: cwmr.1
            }.b);
        } catch (Exception e) {
            b.a(Level.WARNING).t("Could not parse the animated emojis mapping through mdd: %s", e.toString());
            return fcvp.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b(CharSequence charSequence) {
        charSequence.getClass();
        return (String) ((Map) this.a.c()).get(charSequence);
    }
}
