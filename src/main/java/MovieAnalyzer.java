import java.util.List;

@FunctionalInterface
public interface MovieAnalyzer<R> {
    R analyze(List<Movie> movies);
}
