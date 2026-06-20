package com.brunolemus.snake

import S2D.core.{Drawing, Window}
import S2D.types.Color
import cats.effect.{IO, Resource, ResourceApp}
import scala.scalanative.unsafe.*

@extern
@link("SDL2")
object SDL:
  def SDL_GL_SetAttribute(attr: CInt, value: CInt): CInt = extern

object Main extends ResourceApp.Forever:

  // macOS requires a Core Profile context for OpenGL 3.3+
  private val SDL_GL_CONTEXT_MAJOR_VERSION = 17
  private val SDL_GL_CONTEXT_MINOR_VERSION = 18
  private val SDL_GL_CONTEXT_PROFILE_MASK  = 21
  private val SDL_GL_CONTEXT_PROFILE_CORE  = 0x0001

  override def run(args: List[String]): Resource[IO, Unit] =
    Resource.pure {
      println("S2D Project Template")
      println("Starting S2D application...")

      SDL.SDL_GL_SetAttribute(SDL_GL_CONTEXT_MAJOR_VERSION, 3)
      SDL.SDL_GL_SetAttribute(SDL_GL_CONTEXT_MINOR_VERSION, 3)
      SDL.SDL_GL_SetAttribute(SDL_GL_CONTEXT_PROFILE_MASK, SDL_GL_CONTEXT_PROFILE_CORE)

      // Create a window using S2D
      Window.create(800, 600, "My S2D Application")

      // Main game loop
      while !Window.shouldClose do
        Drawing.beginFrame()
        Drawing.clear(Color.fromHex("#3498DB").getOrElse(Color.Blue))

        // TODO: Add your game logic here

        Drawing.endFrame()
      Window.close()
      println("S2D application terminated.")
    }

end Main
