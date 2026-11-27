package kz.footballhub.app;
import org.junit.Test; import static org.junit.Assert.*;
public class VersionTest { @Test public void semverFormat(){assertTrue("1.0.0".matches("\\d+\\.\\d+\\.\\d+"));} }
