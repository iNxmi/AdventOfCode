{
  description = "Java 25 and Gradle development environment";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
  };

  outputs = { self, nixpkgs }:
    let
      systems = [ "x86_64-linux" "aarch64-linux" "x86_64-darwin" "aarch64-darwin" ];
      forAllSystems = f: nixpkgs.lib.genAttrs systems (system: f nixpkgs.legacyPackages.${system});
    in
    {
      devShells = forAllSystems (pkgs:
        let
          jdk = pkgs.jdk25;
          gradle = pkgs.gradle_9.override { java = jdk; };
        in
        {
          default = pkgs.mkShell {
            packages = [
              jdk
              gradle
            ];

            JAVA_HOME = "${jdk}";

            shellHook = ''
                java --version
                gradle -v
              '';
          };
        });
    };
}
