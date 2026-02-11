package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ezdu extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ezdu() {
        super(ezdv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        ezdv ezdvVar = (ezdv) this.instance;
        ezdv ezdvVar2 = ezdv.a;
        evtg evtgVar = ezdvVar.f;
        if (!evtgVar.c()) {
            ezdvVar.f = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, ezdvVar.f);
    }
}
